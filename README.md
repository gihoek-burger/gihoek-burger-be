# gihoek-burger-be

기획버거 백엔드

## 🛠️ 개발 환경

| 구분 | 버전 | 참고 |
| --- | --- | --- |
| Java | 21 | Gradle toolchain으로 고정 |
| Spring Boot | 4.1.x | 3.x 예제 코드와 다른 부분이 있을 수 있음 |
| 빌드 도구 | Gradle | `./gradlew`로 실행 |
| DB | MySQL 8.4 LTS | 로컬도 같은 버전 사용 (Docker 권장) |

## 🚀 실행

> DB 접속 설정을 아직 추가하기 전이라, 설정 전에는 실행에 실패합니다.

```bash
./gradlew bootRun   # macOS·Linux
```

```powershell
.\gradlew.bat bootRun   # Windows
```

## 🔐 환경변수

- API 키·DB 주소 등 민감한 값은 `.env`에만 저장
- `.env`는 `.gitignore`에 포함하고 **절대 커밋하지 않음**
- 필요한 변수 이름은 `.env.example`에 값 없이 정리
- 실제 값은 디스코드 비공개 채널로만 공유

## 📁 패키지 구조

패키지는 도메인(브랜치 영역)별로 나누고, 공통 설정·예외·응답·AI 공통 모듈은 `global`에 둡니다.

```
com.umc11th.gihoekburger
├─ domain/
│  ├─ project/
│  │  ├─ controller/
│  │  ├─ service/
│  │  ├─ repository/
│  │  ├─ entity/
│  │  └─ dto/
│  └─ evidence/ ...      # 영역마다 같은 구조
└─ global/
   ├─ config/            # 보안·Swagger 등 설정
   ├─ exception/         # 에러 코드 enum·예외 처리
   ├─ response/          # 공통 응답 형식
   └─ ai/                # AI 공통 모듈 (호출·캐시·기록·원문 대조)
```

## 🌿 브랜치 전략

| 브랜치 | 용도 |
| --- | --- |
| `main` | 배포용. 머지되면 자동 배포 (GitHub Actions → EC2) |
| `develop` | 개발 통합. 모든 기능 브랜치는 develop으로 PR |

- `main`·`develop`은 보호 브랜치: 삭제·직접 push 금지, PR 승인 1명 필수
- **develop → main**은 배포할 때만 PR로 머지 (팀장이 올리고 다른 1명 승인)
- 작업은 항상 최신 `develop`에서 새 브랜치를 만들어 시작
- 형식: `종류/영역-작업내용` (영어 소문자 + 하이픈), 이슈 번호는 넣지 않음
  - 예: `feat/evidence-search`, `fix/burger-drag`, `refactor/ai-common-retry`
- 머지된 기능 브랜치는 자동 삭제

| 종류 | 언제 |
| --- | --- |
| feat | 새 기능 |
| fix | 버그 수정 |
| refactor | 동작은 그대로, 코드 개선 |
| chore | 설정·배포·패키지·문서 |

| 영역 | 담당 기능 |
| --- | --- |
| auth | 로그인·약관·탈퇴 |
| home | 프로젝트 목록 |
| chat | 채팅 |
| notice | 공고 넣기·분석·칸 만들기 |
| burger | 버거·구조도 |
| feedback | 앞뒤 피드백 |
| evidence | 근거 |
| ai | AI 공통 모듈 |
| export | 기획서 만들기·도식·파일 |
| share | 보기 링크·휴지통 |
| common | 공통 컴포넌트·설정 |

## ✏️ 커밋 메시지

- 형식: `타입: 내용` (내용은 한국어, 끝에 마침표 없음)
  - 예: `feat: 근거 카드 담기 버튼 추가`
- 커밋 하나에는 작업 하나만

| 타입 | 언제 |
| --- | --- |
| feat | 새 기능 |
| fix | 버그 수정 |
| refactor | 동작은 그대로, 코드 개선 |
| style | 포맷·세미콜론 등 (동작 변화 없음) |
| design | CSS·UI 디자인 변경 |
| docs | 문서 수정 |
| test | 테스트 코드 |
| chore | 설정·패키지·빌드 |
| rename | 파일·폴더 이름 변경 |
| remove | 파일 삭제 |

## 📋 작업 관리

- 작업은 GitHub 이슈로 만들고, 팀 GitHub Projects 보드에서 프론트·백엔드를 함께 관리
  - 백엔드 이슈는 만들 때 오른쪽 **Projects → 기획버거 개발**을 직접 선택
- 보드 상태: Todo → In Progress(작업 시작) → In Review(PR 올림) → Done(머지)
- 이슈 하나에 작업 하나, PR 하나는 이슈 하나를 닫음
- 이슈 제목: `[종류] 작업 내용` (예: `[feat] 근거 카드 담기 버튼`)
- 담당자(Assignee)와 라벨(종류, 영역) 지정
- 버그도 이슈로 등록 (`fix` 라벨)

## 🔀 PR

- 제목은 커밋 메시지와 같은 형식 (예: `feat: 근거 찾기 API 구현`)
- 본문에 `Closes #이슈번호` 작성
- **본인 제외 1명 이상 승인** 후 머지
- PR이 올라오면 **24시간 안에** 리뷰
- 충돌은 PR을 올린 사람이 해결
- 머지 방식
  - 기능 브랜치 → develop: **Squash and merge**
  - develop → main: **Create a merge commit**

## 👀 코드 리뷰

- 질문과 제안 위주로 하고, 꼭 고쳐야 하는 것과 의견을 구분
  - `[필수]` 머지 전에 고쳐야 하는 것 (버그, 보안, 컨벤션 위반)
  - `[제안]` 고치면 좋지만 작성자가 판단
  - `[질문]` 이해가 안 되는 부분
- 리뷰가 끝나면 Approve, 수정이 필요하면 Request changes

## 💻 코드 스타일

### 공통

- 포맷터·린터 설정을 레포에 포함하고 모두 같은 설정 사용
- 변수·함수는 camelCase, 클래스는 PascalCase, 상수는 UPPER_SNAKE_CASE
- 이름은 줄임말 없이 뜻이 드러나게 (`res` → `response`)
- PR을 올리기 전에 포맷·린트·빌드 통과 확인
- 주석은 코드만 봐서는 알 수 없는 이유를 적을 때만
- 쓰지 않는 코드·import, `System.out.println`은 지우고 올림

### 백엔드

- 포맷: IntelliJ 기본 포맷터 + 레포의 `.editorconfig`, 커밋 전에 Reformat Code·Optimize Imports 실행
- 와일드카드 import(`import ...*`) 금지
- 패키지 이름은 소문자 한 단어 (하이픈 불가)
- 클래스 이름: `XxxController`, `XxxService`, `XxxRepository`, 엔티티는 접미사 없이 (예: `Project`)
- 요청·응답 DTO는 `XxxRequest` / `XxxResponse`, `record`로 작성
- Controller는 요청·응답만 맡고, 비즈니스 로직은 Service에 작성
- 엔티티를 그대로 응답하지 않고 DTO로 바꿔서 응답
- 의존성 주입은 생성자 주입 (`@RequiredArgsConstructor` + `private final`)
- 엔티티
  - `@Setter`를 쓰지 않고, 값 변경은 이름 있는 메서드로 (예: `moveToTrash()`)
  - 생성·수정 시각은 `BaseEntity`를 상속해서 관리
  - 연관관계는 `FetchType.LAZY`
- 예외는 에러 코드 enum 한 곳에서 관리하고 `@RestControllerAdvice`에서 처리
- DB 테이블·컬럼 이름은 snake_case, 테이블 이름은 복수형 (ERD와 같게)
- Controller 메서드마다 Swagger `@Operation(summary = "...")` 작성

## 🌐 API·응답 규칙

- 경로는 소문자 명사, 여러 개인 자원은 복수형, 여러 단어는 하이픈 (예: `/projects/{projectId}/blocks`, `/export-paragraphs/{paragraphId}`)
- 프로젝트에 하나뿐인 자원은 단수 (예: `/projects/{projectId}/notice`)
- 행동은 HTTP 메서드로 표현: 조회 GET, 생성 POST, 일부 수정 PATCH, 삭제 DELETE
- 메서드로 표현하기 어려운 동작(분석·검색·복구 등)만 경로 끝에 동사 (예: `/notice/analyze`, `/evidences/search`)
- 경로 변수는 무엇의 ID인지 드러나게 (`{id}` 대신 `{projectId}`)
- 날짜·시간은 ISO 8601 문자열 (예: `2026-01-10T18:00:00`)
- 응답은 성공·실패 모두 같은 형식으로 감쌈

```json
{
  "isSuccess": true,
  "code": "COMMON200",
  "message": "성공입니다.",
  "result": {}
}
```

- 실패하면 `isSuccess: false`, `result: null`, `code`는 에러 코드 enum 값 (예: `PROJECT404`)

## 🤖 AI 기능 구현 규칙

- 개발·시연에 쓰는 모델은 하나로 통일 (개발은 무료 등급, 시연·사용자 테스트는 같은 모델의 유료 등급)
- AI 호출은 **공통 모듈로만** (호출·실패 처리·캐시·호출 기록·원문 대조)
- 프롬프트는 코드와 분리해 파일로 관리하고, 바꾸면 변경 기록에 남김
- AI가 만든 숫자·인용은 **코드로 원문과 대조**한 뒤 사용자에게 보여 줌
