# gihoek-burger-be

기획버거 백엔드

## 🛠️ 기술 스택

- Java 21, Spring Boot 4.1.x, Gradle
- Spring Web, Validation, Spring Data JPA, Lombok, Swagger(springdoc)
- MySQL 8.4 LTS (로컬도 같은 버전, Docker 권장)

## 🚀 실행

Docker(Docker Desktop 또는 Rancher Desktop)를 켜 둔 상태에서 진행합니다.

1. `.env.example`을 복사해 `.env`를 만들고 값 채우기

   ```
   DB_URL=jdbc:mysql://localhost:3306/gihoekburger
   DB_USERNAME=원하는 이름 (root 제외)
   DB_PASSWORD=원하는 비밀번호
   ```

2. DB 실행 (3306이 사용 중이면 `.env`에 `DB_PORT=3307`을 추가하고 `DB_URL`의 포트도 변경)

   ```bash
   docker compose up -d
   ```

3. 서버 실행

   ```powershell
   .\gradlew.bat bootRun   # Windows
   ```

   ```bash
   ./gradlew bootRun       # macOS·Linux
   ```

- Swagger: http://localhost:8080/swagger-ui/index.html
- 테스트(`build`, `test`)도 DB가 켜져 있어야 통과합니다.

## 🔐 환경변수

- 민감한 값은 `.env`에만 저장하고 **절대 커밋하지 않기**
- 필요한 변수 이름은 `.env.example`에 정리
- 실제 값은 디스코드 비공개 채널로만 공유

## 📁 패키지 구조

```
com.umc11th.gihoekburger
├─ domain/
│  └─ {도메인}/
│     ├─ controller/
│     ├─ service/
│     ├─ repository/
│     ├─ entity/
│     └─ dto/
│        ├─ request/
│        └─ response/
└─ global/
   ├─ config/       # JPA Auditing, Swagger 설정
   ├─ entity/       # BaseEntity (생성·수정 시각)
   ├─ exception/    # ErrorCode, GeneralException, GlobalExceptionHandler
   ├─ response/     # ApiResponse
   └─ ai/           # AI 공통 모듈
```

| 도메인 | 담당 기능 |
| --- | --- |
| auth | 로그인·약관·탈퇴 |
| home | 프로젝트 목록·생성 |
| chat | 채팅 |
| notice | 공고 넣기·분석·칸 만들기 |
| burger | 버거·구조도 |
| feedback | 앞뒤 피드백 |
| evidence | 근거 |
| export | 기획서 만들기·도식·파일 |
| share | 보기 링크·휴지통 |

## 📦 응답과 예외

모든 응답은 같은 형식을 사용합니다.

```json
{
  "isSuccess": true,
  "code": "COMMON200",
  "message": "성공입니다.",
  "result": {}
}
```

```java
return ApiResponse.success(result);                  // 성공
throw new GeneralException(ErrorCode.COMMON404);     // 실패
```

- 에러 코드는 도메인 구분 없이 `ErrorCode` 한 곳에서 관리 (예: `PROJECT404`)
- 실패하면 `isSuccess: false`, `result: null`

## 💻 코드 규칙

- Controller는 요청·응답만, 비즈니스 로직은 Service에
- 클래스: `XxxController` `XxxService` `XxxRepository`, 엔티티는 접미사 없이
- DTO는 `XxxRequest` / `XxxResponse` (`record`), 엔티티를 그대로 응답하지 않기
- 의존성 주입은 `@RequiredArgsConstructor` + `private final`
- 엔티티: `@Setter` 금지, `BaseEntity` 상속, 연관관계는 `FetchType.LAZY`
- DB 이름은 snake_case, 테이블 이름은 복수형
- Controller 메서드마다 `@Operation(summary = "...")`
- 와일드카드 import, `System.out.println`, 안 쓰는 코드 금지
- 커밋 전에 Reformat Code·Optimize Imports 실행

## 🌐 API 경로

- 소문자 명사, 복수형, 여러 단어는 하이픈 (예: `/projects/{projectId}/blocks`)
- 프로젝트에 하나뿐인 자원은 단수 (예: `/projects/{projectId}/notice`)
- 동작은 HTTP 메서드로 (GET·POST·PATCH·DELETE), 어려울 때만 동사 (예: `/evidences/search`)
- 날짜·시간은 ISO 8601

## 🤖 AI 구현 규칙

- 모델은 하나로 통일하고, AI 호출은 **공통 모듈(`global/ai`)로만**
- 프롬프트는 파일로 분리하고 변경 기록 남기기
- AI가 만든 숫자·인용은 **코드로 원문과 대조**한 뒤 보여 주기

## 🤝 협업 규칙

| 항목 | 규칙 |
| --- | --- |
| 브랜치 | `종류/영역-작업내용` (예: `feat/evidence-search`), 최신 `develop`에서 생성 |
| 커밋 | `타입: 내용` (예: `feat: 근거 카드 담기 버튼 추가`) |
| 타입 | feat, fix, refactor, style, design, docs, test, chore, rename, remove |
| 이슈 | `[종류] 작업 내용`, 담당자·라벨 지정, Projects는 **기획버거 개발** 선택 |
| PR | `develop`으로, 본문에 `Closes #번호`, 1명 승인, 24시간 안에 리뷰 |
| 머지 | 기능 → `develop`은 Squash, `develop` → `main`은 Merge commit |
| 리뷰 | `[필수]` `[제안]` `[질문]` |

`main`·`develop`에는 직접 push하지 않습니다. `main`에 머지되면 자동 배포됩니다.
