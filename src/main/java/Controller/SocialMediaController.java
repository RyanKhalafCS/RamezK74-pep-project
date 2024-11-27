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
     * Calls the acctService.register method to register a user account in the account database, 
     * given account information that is read from a Context object. If successful, responds to 
     * the user's request with a json String containing the account information with a status of 200. 
     * If unsuccessful, responds with an empty String and a response of 400.
     * @param ctx The Javalin Context object should contain the user's account information.
     */
    public void register(Context ctx) {
        try
        {
            ObjectMapper mapper = new ObjectMapper();
            Account newUser = acctService.register(mapper.readValue(ctx.body(), Account.class));
            /*if(newUser == null)
                throw new Exception(); */
            ctx.json(newUser);
        }
        catch(Exception e)//(JsonProcessingException j)
        {
            ctx.status(400);
            ctx.result("");
        }
    }

    /*
     * Queries the account table for the given account information.
     * @param ctx The Javalin Context object will be used to supply the account username and password.
     * 
     * @return The account information for the account that was logged into.
     */
    public void login(Context ctx) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            Account acct = acctService.login(mapper.readValue(ctx.body(), Account.class));
            ctx.json(acct);
        } catch (Exception e) {
            ctx.result("");
            ctx.status(401);
        }
    }

    /*
     * Queries the account table for the given account information.
     * @param username
     * @param password
     * @return The account information for the account that was logged into.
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
     * Queries the account table for the given account information.
     * @param username
     * @param password
     * @return The account information for the account that was logged into.
     */
    public void getAllMessages(Context ctx) {
            List<Message> messages = msgService.getAllMessages();
            ctx.json(messages);
    }

    /*
     * Queries the account table for the given account information.
     * @param username
     * @param password
     * @return The account information for the account that was logged into.
     */
    public void getMessagesByUser(Context ctx) {
        try
        {
            ObjectMapper om = new ObjectMapper();
            List<Message> messages = msgService.getMessagesByUser(om.readValue(ctx.pathParam("account_id"), Integer.class));//ctx does not contain expected type Integer
            ctx.json(messages);
        }
        catch(Exception e)
        {
            ctx.result("");
        }
    }

    /*
     * Queries the account table for the given account information.
     * @param username
     * @param password
     * @return The account information for the account that was logged into.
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
     * Queries the account table for the given account information.
     * @param username
     * @param password
     * @return The account information for the account that was logged into.
     */
    public void deleteMessage(Context ctx) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            Message msg = msgService.deleteMessage(
                mapper.readValue(ctx.pathParam("message_id"), Integer.class));
            /*
            if(msg != null)
                ctx.json(msg);
            else
                ctx.result("");
             */
            ctx.json(msg);

        } catch (Exception e) {
            ctx.result("");
        }
    }

    /*
     * Queries the account table for the given account information.
     * @param username
     * @param password
     * @return The account information for the account that was logged into.
     */
    public void updateMessage(Context ctx) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            Message msg = msgService.updateMessage(
                mapper.readValue(ctx.pathParam("message_id"), Integer.class), 
                ctx.body());

            ctx.json(msg);
        } catch (Exception e) {
            ctx.status(400);
            ctx.result("");
        }
    }
}