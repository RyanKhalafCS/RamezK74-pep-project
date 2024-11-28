package Controller;

import Model.Account;
import Model.Message;
import Service.AccountService;
import Service.MessageService;

import com.fasterxml.jackson.databind.ObjectMapper;

import static org.mockito.ArgumentMatchers.nullable;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.JsonProcessingException;
import io.javalin.Javalin;
import io.javalin.http.Context;
import io.javalin.http.Handler;

/**
 * TODO: You will need to write your own endpoints and handlers for your controller. The endpoints you will need can be
 * found in readme.md as well as the test cases. You should
 * refer to prior mini-project labs and lecture materials for guidance on how a controller may be built.
 */
public class SocialMediaController {
    private static AccountService acctService;
    private static MessageService msgService;

    /**
     * In order for the test cases to work, you will need to write the endpoints in the startAPI() method, as the test
     * suite must receive a Javalin object from this method.
     * In the startAPI() method, we create the endpoints for the application and instantiate the service layer class objects.
     * @return a Javalin app object which defines the behavior of the Javalin controller.
     */
    public Javalin startAPI() {
        Javalin app = Javalin.create();
        app.post("/register", this::register);
        app.post("/login", this::login);
        app.post("/messages", this::createMessage);
        app.get("/messages", this::getAllMessages);
        app.get("/accounts/{account_id}/messages", this::getMessagesByUser);
        app.get("/messages/{message_id}", this::getMessageByID);
        app.delete("/messages/{message_id}", this::deleteMessage);
        app.patch("/messages/{message_id}", this::updateMessage);
        if(acctService == null)
            acctService = new AccountService();
        if(msgService == null)
            msgService = new MessageService();
        return app;
    }

    /**
     * User account information is parsed from the Context object. Calls the acctService.register() 
     * method to register a user account in the account database. If successful, responds to the user's 
     * request with a json String containing the account information with a status of 200. If unsuccessful, 
     * responds with an empty String and a status of 400.
     * @param ctx The Javalin Context object should contain the user's account information.
     */
    public void register(Context ctx) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            Account newUser = acctService.register(mapper.readValue(ctx.body(), Account.class));
            ctx.json(newUser);
        }
        catch(Exception e)//(JsonProcessingException j) dont think we need to check specific exceptions for this project.
        {
            ctx.status(400);
            ctx.result("");
        }
    }

    /*
     * User account information is parsed from the Context object. AcctService.login() method is called to check if 
     * a user with the given username and password exists in the database. If successful, responds to the user's 
     * request with a json String containing the account information with a status of 200. If unsuccessful, responds 
     * with an empty String and a status of 401.
     * @param ctx The Javalin Context object should contain the user's account information.
     */
    public void login(Context ctx) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            Account acct = acctService.login(mapper.readValue(ctx.body(), Account.class));
            ctx.json(acct);
        } catch (Exception e) {
            ctx.status(401);
            ctx.result("");
        }
    }

    /*
     * Message information is parsed from the Context object. Calls the msgService.createMessage() method to insert 
     * a new entry into the message table. If successful, responds to the user's request with a json String containing 
     * the message information with a status of 200. If unsuccessful, responds with an empty String and a status of 400.
     * @param ctx The Javalin Context object should contain the user's message information.
     */
    public void createMessage(Context ctx) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            Message msg = msgService.createMessage(mapper.readValue(ctx.body(), Message.class));
            ctx.json(msg);
        } catch (Exception e) {
            ctx.status(400);
            ctx.result("");
        }
    }

    /*
     * Retrieves all messages from the message table. If successful, responds to the user's request with a json String containing 
     * the messages information with a status of 200. If unsuccessful, responds with an empty List.
     * @param ctx The Javalin Context object. The contents are irrelevant for this method.
     */
    public void getAllMessages(Context ctx) {
            List<Message> messages = msgService.getAllMessages();
            ctx.json(messages);
    }

    /*
     * The user's account_id is parsed from the Context object. Calls the msgService.getMessagesByUser() method to retrieve
     * all messages for the given account_id. If successful, responds to the user's request with a json String containing 
     * the messages information with a status of 200. If unsuccessful, responds with an empty String.
     * @param ctx The Javalin Context object should contain an account_id.
     */
    public void getMessagesByUser(Context ctx) {
        try {
            ObjectMapper om = new ObjectMapper();
            List<Message> messages = msgService.getMessagesByUser(om.readValue(ctx.pathParam("account_id"), Integer.class));
            ctx.json(messages);
        }
        catch(Exception e) {
            ctx.result("");
        }
    }

    /*
     * The message_id is parsed from the Context object. Calls the msgService.getMessageByID() method to retrieve a specified 
     * message from the message table. If successful, responds to the user's request with a json String containing 
     * the message information with a status of 200. If unsuccessful, responds with an empty String.
     * @param ctx The Javalin Context object should contain a message_id.
     */
    public void getMessageByID(Context ctx) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            Message msg = msgService.getMessageByID(mapper.readValue(ctx.pathParam("message_id"), Integer.class));
            ctx.json(msg);
        } catch (Exception e) {
            ctx.result("");
        }
    }

    /*
     * The message_id is parsed from the Context object. Calls the msgService.deleteMessage() method to remove an entry from 
     * the message table. If successful, responds to the user's request with a json String containing the deleted message 
     * information with a status of 200. If unsuccessful, responds with an empty String.
     * @param ctxThe Javalin Context object should contain a message_id.
     */
    public void deleteMessage(Context ctx) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            Message msg = msgService.deleteMessage(
                mapper.readValue(ctx.pathParam("message_id"), Integer.class));
            ctx.json(msg);
        } catch (Exception e) {
            ctx.result("");
        }
    }

    /*
     * The message_id and message_text is parsed from the Context object. Calls the msgService.updateMessage() method to 
     * update an entry in the message table. If successful, responds to the user's request with a json String containing the updated message 
     * information with a status of 200. If unsuccessful, responds with an empty String and a status of 400.
     * @param ctx The Javalin Context object should contain a message_id and message_text.
     */
    public void updateMessage(Context ctx) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            final int START = 18;
            final int END = ctx.body().length() - 3;
            String newText = ctx.body().substring(START, END);
            Message msg = msgService.updateMessage(
                mapper.readValue(ctx.pathParam("message_id"), Integer.class), newText);
            ctx.json(msg);
        } catch (Exception e) {
            ctx.status(400);
            ctx.result("");
        }
    }
}