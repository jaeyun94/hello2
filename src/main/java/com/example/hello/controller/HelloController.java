package com.example.hello.controller;

import com.example.hello.dto.RequestLogin;
import org.springframework.web.bind.annotation.*;

/**
 * Request :
 * POST /api/user/ Http 1.1  ---> Method Path  현재사용하는 HTTP VER
 * Host : api.example.com    ---> host address
 * Content-type : Application.Json ->
 * <공백줄>
 * {
 *             ---> Request Body
 *      name = "박재윤"
 * }
 *
 * Response:
 * Http/ 1.1 200 Ok     ---> Http Ver, 응답모드(Status code)
 * Content-type : Application/Json ->
 * ...
 * <공백줄>
 * {
 *        json data ...
 * }
 *
 * Http Method:
 * GET : 조회
 * POST : 생성 또는 처리
 * PUT : 생성
 * PATCH : 수정
 * DELETE : 삭제
 * HEAD : 헤더만 조회
 * OPTION : 어떠한 Method를 지원하는가?
 *
 * 응답코드 :
 * 1xx : 정보
 * 2xx : 성공
 * 3xx : redirect(다른 페이지로 보냄)
 * 4xx : client error
 * 5xx : server error
 *
 * 200 : Ok
 * 400 : Bad Request, 요청 형식이 잘못됨
 * 401 : Unauthorized, 인증안됨
 * 403 : Forbidden, 인가안됨
 * 404 : Not Found, 해당 페이지 없음
 * 405 : Method not allowed, 해당 메소드를 지원하지 않음
 * 500 : Internal Server Error,
 *
 * */

// 인증 : Authentication
// 인가 : Authorization

@RestController
public class HelloController {
    @GetMapping("/hello")
    public String hello(@RequestParam(defaultValue = "World") String name) {
        return "Hello, " + name + "!";
    }

    /**
     * login()함수를 정의하세요
     * Method: Get
     * parameter1 : String id
     * parameter2 : String password
     * <p>
     * id == test@example.com  &&  password == "1234" 이면 "Ok"를 반환
     * 아니면 "FAILED"를 반환하세요.
     *
     *
     */

    @GetMapping("/login")
    public String login(@RequestParam(defaultValue = "") String id,
                        @RequestParam(defaultValue = "") String password) {

        if (id.equals("test@example.com") && password.equals("1234")) {
            return "Ok";
        }

        return "FAILED";
    }

    @PostMapping("/login")
    public String signin(@RequestBody RequestLogin login) {
        if (login.getId().equals("test@example.com") && login.getPassword().equals("1234"))
            return "Ok";

        return "FAILED";
    }


}
