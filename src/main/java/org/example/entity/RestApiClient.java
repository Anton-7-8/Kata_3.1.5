package org.example.entity;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;
import java.util.List;

public class RestApiClient {
    private static final String BASE_URL = "http://94.198.50.185:7081/api/users";
    private static RestTemplate restTemplate = new RestTemplate();
    private static String sessionId;

    public static void main(String[] args) {
        StringBuilder resultCode = new StringBuilder();

        try {
            // 1. Получение всех пользователей и сохранение session id
            ResponseEntity<List> response = restTemplate.getForEntity(BASE_URL, List.class);
            sessionId = response.getHeaders().getFirst("Set-Cookie");
            System.out.println("Session ID: " + sessionId);

            // 2. Добавление нового пользователя
            User newUser = new User(3L, "James", "Brown", (byte) 30);
            String addResult = addUser(newUser);
            resultCode.append(addResult);
            System.out.println("Add result: " + addResult);

            // 3. Изменение пользователя
            User updatedUser = new User(3L, "Thomas", "Shelby", (byte) 35);
            String updateResult = updateUser(updatedUser);
            resultCode.append(updateResult);
            System.out.println("Update result: " + updateResult);

            // 4. Удаление пользователя
            String deleteResult = deleteUser(3L);
            resultCode.append(deleteResult);
            System.out.println("Delete result: " + deleteResult);

            System.out.println("Final code: " + resultCode.toString());
            System.out.println("Code length: " + resultCode.length());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String addUser(User user) {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Cookie", sessionId);
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<User> request = new HttpEntity<>(user, headers);
        ResponseEntity<String> response = restTemplate.postForEntity(BASE_URL, request, String.class);

        return response.getBody();
    }

    private static String updateUser(User user) {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Cookie", sessionId);
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<User> request = new HttpEntity<>(user, headers);
        ResponseEntity<String> response = restTemplate.exchange(BASE_URL, HttpMethod.PUT, request, String.class);

        return response.getBody();
    }

    private static String deleteUser(Long userId) {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Cookie", sessionId);

        HttpEntity<String> request = new HttpEntity<>(headers);
        ResponseEntity<String> response = restTemplate.exchange(
                BASE_URL + "/" + userId,
                HttpMethod.DELETE,
                request,
                String.class
        );

        return response.getBody();
    }
}