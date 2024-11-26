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
     * @return a Javalin app object which defines the behavior of the Javalin controller.
     */
    public Javalin startAPI() {
        Javalin app = Javalin.create();
        //app.post("localhost:8080/register", SocialMediaController.register);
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
     * This is an example handler for an example endpoint.
     * @param context The Javalin Context object manages information about both the HTTP request and response.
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

    /**
     * This is an example handler for an example endpoint.
     * @param context The Javalin Context object manages information about both the HTTP request and response.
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
     * 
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
     * 
     */
    public void getAllMessages(Context ctx) {
            List<Message> messages = msgService.getAllMessages();
            ctx.json(messages);
    }

    /*
     * 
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
     * 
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
     * 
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
     * FIX: update should also update the message.time_posted_epoch, posted_by account too maybe.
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