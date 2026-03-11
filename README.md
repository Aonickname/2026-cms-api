# 2026 신입 Back-End 개발자 코딩 과제 - 간단한 CMS REST API

2026년도 신입 Back-End 개발자 코딩 과제, 
간단한 CMS(Contents Management System) REST API 를 구현

## Spec

- Java 25
- spring Boot 4
- Spring security 6
- JPA
- H2

## 실행 및 테스트 방법
1. **프로젝트 빌드 및 실행**
   - ./gradlew bootRun
   - http://localhost:8080/contents
   
2. **H2 Console 접속**
   - http://localhost:8080/h2-console
   - User: sa / Password: 없음

3. **기본 계정**
   - 관리자 계정
     - ID: admin@malgn.com / Password: 1234 (ROLE_ADMIN)
   - 일반 계정
     - ID: user@malgn.com / Password: 1234 (ROLE_USER)


## 핵심 구현 내용
- CRUD, 페이징 처리
- Spring Security기반 인증 및 권한 제어
  - RBAC: ROLE_USER, ROLE_ADMIN
  - 일반 사용자는 본인이 작성한 글만 수정/삭제 가능, 관리자는 모든 컨텐츠를 관리할 수 있음

## 추가 구현 기능
- 조회수 자동 증가 기능
- 게시글 수정 시 "(수정됨)" 표시
- 회원가입 기능

## 예외 처리
- 중복 회원가입 방지

## AI 도구 및 참고 자료
- 활용 도구: Gemini 3

## REST API 명세서 (API Documentation)

### 1. 게시글 관련 (Contents)
| 기능 | 메서드 | URL | 설명 | 권한 |
| :--- | :---: | :--- | :--- | :--- |
| 목록 조회 | `GET` | `/api/contents` | 전체 게시글을 페이지 단위로 조회 | 전체 공개 |
| 상세 조회 | `GET` | `/api/contents/{id}` | 특정 게시글 상세 조회 (조회수 증가) | 전체 공개 |
| 글 등록 | `POST` | `/api/contents` | 새로운 게시글 작성 | 로그인 유저 |
| 글 수정 | `PUT` | `/api/contents/{id}` | 게시글 제목/내용 수정 | 작성자/관리자 |
| 글 삭제 | `DELETE` | `/api/contents/{id}` | 게시글 삭제 | 작성자/관리자 |

### 2. 사용자 관련 (Users)
| 기능 | 메서드 | URL | 설명 | 권한 |
| :--- | :---: | :--- | :--- | :--- |
| 회원가입 | `POST` | `/user` | 신규 회원 등록 (이메일 중복 체크 포함) | 전체 공개 |
| 로그인 | `POST` | `/login` | 스프링 시큐리티 기반 폼 로그인 | 전체 공개 |


