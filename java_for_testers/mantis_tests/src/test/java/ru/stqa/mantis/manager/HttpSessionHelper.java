package ru.stqa.mantis.manager;

import okhttp3.*;

import java.io.IOException;
import java.net.CookieManager;
import java.net.CookiePolicy;


public class HttpSessionHelper extends HelperBase {

    OkHttpClient client;

    public HttpSessionHelper(ApplicationManager manager) {
        super(manager);

        CookieManager cookieManager = new CookieManager();
        cookieManager.setCookiePolicy(CookiePolicy.ACCEPT_ALL);

        client = new OkHttpClient.Builder()
                .cookieJar(new JavaNetCookieJar(cookieManager))
                .build();
    }

    public void login(String username, String password) {
        RequestBody request1FormBody = new FormBody.Builder()
                .add("username", username)
                .build();
        Request request1 = new Request.Builder()
                .url("%s/login_page.php".formatted(manager.property("web.baseUrl")))
                .post(request1FormBody)
                .build();
        try (Response response1 = client.newCall(request1).execute()) {
            if (!response1.isSuccessful()) throw new RuntimeException("Unexpected code " + response1);
            String body = response1.body().string();
            String loginTokenPrefix = "<input type=\"hidden\" name=\"login_token\" value=\"";
            int tokenStart = body.indexOf(loginTokenPrefix) + loginTokenPrefix.length();
            int tokenEnd = body.indexOf("\"", tokenStart);
            String token = body.substring(tokenStart, tokenEnd);

            RequestBody request2FormBody = new FormBody.Builder()
                    .add("login_token", token)
                    .add("username", username)
                    .add("password", password)
                    .build();
            Request request2 = new Request.Builder()
                    .url("%s/login.php".formatted(manager.property("web.baseUrl")))
                    .post(request2FormBody)
                    .build();
            try (Response response2 = client.newCall(request2).execute()) {
                if (!response2.isSuccessful()) throw new RuntimeException("Unexpected code " + response2);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean isLoggedIn() {
        Request request = new Request.Builder()
                .url(manager.property("web.baseUrl"))
                .build();
        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) throw new RuntimeException("Unexpected code " + response);
            String body = response.body().string();
            return body.contains("<span class=\"user-info\">");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

