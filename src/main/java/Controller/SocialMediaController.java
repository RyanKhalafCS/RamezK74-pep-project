package Controller;

import Model.Account;
import Service.AccountService;
import com.fasterxml.jackson.databind.ObjectMapper;

import static org.mockito.ArgumentMatchers.nullable;

import com.fasterxml.jackson.core.JsonProcessingException;
import io.javalin.Javalin;
import io.javalin.http.Context;

/**
 * TODO: You will need to write your own endpoints and handlers for your controller. The endpoints you will need can be
 * found in readme.md as well as the test cases. You should
 * refer to prior mini-project labs and lecture materials for guidance on how a controller may be built.
 */
public class SocialMediaController {

    private AccountService acctService;

    /**
     * In order for the test cases to work, you will need to write the endpoints in the startAPI() method, as the test
     * suite must receive a Javalin object from this method.
     * @return a Javalin app object which defines the behavior of the Javalin controller.
     */
    public Javalin startAPI() {
        Javalin app = Javalin.create();
        app.post("localhost:8080/register", this::register);
        app.post("localhost:8080/login", this::login);
        app.post("localhost:8080/messages", this::createMessage);
        app.get("localhost:8080/messages", this::getAllMessages);
        app.get("localhost:8080/accounts/{account_id}/messages", this::getMessagesByUser);
        app.get("localhost:8080/messages/{message_id}", this::getMessageByID);
        app.delete("localhost:8080/messages/{message_id}", this::deleteMessage);
        app.patch("localhost:8080/messages/{message_id}", this::updateMessage);
        acctService = new AccountService();
        return app;
    }

    /**
     * This is an example handler for an example endpoint.
     * @param context The Javalin Context object manages information about both the HTTP request and response.
     */
    private void register(Context context) {
        try
        {
            context.json("sample text");
            ObjectMapper mapper = new ObjectMapper();
            Account acct = mapper.readValue(context.body(), Account.class);
            Account newUser = acctService.registerUser(acct);
            if(newUser != null)
            {
                context.json(mapper.writeValueAsString(newUser));
                context.status(200);
            }
            else
            {
                context.status(400);
            }
        }
        catch(JsonProcessingException j)
        {
            j.getStackTrace();
        }
    }

    /**
     * This is an example handler for an example endpoint.
     * @param context The Javalin Context object manages information about both the HTTP request and response.
     */
    private void login(Context context) {
        context.json("sample text");
    }

    /*
     * 
     */
    private void createMessage(Context context) {
        context.json("sample text");
    }

    /*
     * 
     */
    private void getAllMessages(Context context) {
        context.json("sample text");
    }

    /*
     * 
     */
    private void getMessagesByUser(Context context) {
        context.json("sample text");
    }

    /*
     * 
     */
    private void getMessageByID(Context context) {
        context.json("sample text");
    }

    /*
     * 
     */
    private void deleteMessage(Context context) {
        context.json("sample text");
    }

    /*
     * 
     */
    private void updateMessage(Context context) {
        context.json("sample text");
    }
}