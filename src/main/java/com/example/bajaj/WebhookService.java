private void submitSolution(String webhookUrl, String accessToken, String finalQuery) {
    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_JSON);
    accessToken = accessToken.trim();  // Trim spaces

    headers.set("Authorization", "Bearer " + accessToken);

    System.out.println("Authorization header: " + headers.getFirst("Authorization"));

    Map<String, String> body = new HashMap<>();
    body.put("finalQuery", finalQuery);

    HttpEntity<Map<String, String>> entity = new HttpEntity<>(body, headers);

    try {
        ResponseEntity<String> response = restTemplate.postForEntity(webhookUrl, entity, String.class);
        System.out.println("Submission response status: " + response.getStatusCode());
        System.out.println("Submission response body: " + response.getBody());
    } catch (HttpClientErrorException e) {
        System.err.println("Submission HTTP error: " + e.getStatusCode() + " - " + e.getResponseBodyAsString());
    } catch (Exception e) {
        e.printStackTrace();
    }
}
