package org.example;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.AnswerCallbackQuery;
import org.telegram.telegrambots.meta.api.methods.CopyMessage;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditMessageReplyMarkup;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditMessageText;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.util.List;

public class Bot extends TelegramLongPollingBot {
    private boolean screaming = false;      //режим  скриминг

    private KeyBoard keyBoard;


    InlineKeyboardButton next = InlineKeyboardButton.builder()          //кнопка некс
            .text("Next").callbackData("next")
            .build();

    InlineKeyboardButton msg = InlineKeyboardButton.builder()          //кнопка некс
            .text("MSG").callbackData("msg")
            .build();

    InlineKeyboardButton back = InlineKeyboardButton.builder()          //кнопка бек
            .text("Back").callbackData("back")
            .build();

    InlineKeyboardButton url = InlineKeyboardButton.builder()           //кнопка юрл
            .text("Tutorial")
            .url("https://core.telegram.org/bots/api")
            .build();

    private InlineKeyboardMarkup keyboardM1 = InlineKeyboardMarkup.builder()        //клавиатура1 с одной кнопкой
            .keyboardRow(List.of(next))
            .keyboardRow(List.of(msg))
            .build();

    private InlineKeyboardMarkup keyboardM2 = InlineKeyboardMarkup.builder()        //клавиатура2 с  2 кнопками
            .keyboardRow(List.of(back))
            .keyboardRow(List.of(url))
            .build();

    @Override
    public String getBotUsername() {            //имя бота
        return "IvansBot";
    }

    @Override
    public String getBotToken() {               //токен  бота
        return "7577428626:AAFXf0JYl6-knf3u9wKdJkaq0caJG1T-oK8";
    }

    @Override
    public void onUpdateReceived(Update update) {           //методы работы
        if (update.hasMessage()) {
            var msg = update.getMessage();
            var user = msg.getFrom();
            var id = user.getId();
            var txt = msg.getText();
//        sendText(id, msg.getText());
            System.out.println(user.getFirstName() + " wrote " + msg.getText());

            if (msg.isCommand()) {                  //проверка на команды
                if (txt.equals("/scream")) {
                    screaming = true;
                } else if (txt.equals("/whisper")) {
                    screaming = false;
                } else if (txt.equals("/menu")) {
                    sendMenu(id, "<b>Menu 1</b>", keyboardM1);
                }
            }else if (screaming) {
                scream(id, update.getMessage());
            } else {
                sendText(id, (user.getFirstName() + ", и тебе "));
                copyMessage(id, msg.getMessageId());
            }
        } else if (update.hasCallbackQuery()) { // Добавляем обработку callback_query
            var callbackQuery = update.getCallbackQuery();
            var queryId = callbackQuery.getId();
            var data = callbackQuery.getData();
            var msgId = callbackQuery.getMessage().getMessageId();
            var chatId = callbackQuery.getMessage().getChatId();

            buttonTap(chatId, queryId, data, msgId); // Вызываем метод обработки нажатия
        }
    }


    public void sendMenu(Long who, String txt, InlineKeyboardMarkup kb) {       //меню
        SendMessage sm = SendMessage.builder()
                .chatId(who.toString())
                .parseMode("HTML").text(txt)
                .replyMarkup(kb).build();

        try {
            execute(sm);
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
    }

    public void buttonTap(Long id, String queryId, String data, int msgId) {        //нажатие кнопок

        EditMessageText newTxt = EditMessageText.builder()
                .chatId(id.toString())
                .messageId(msgId)
                .text("")
                .build();

        EditMessageReplyMarkup newKb = EditMessageReplyMarkup.builder()
                .chatId(id.toString())
                .messageId(msgId)
                .build();

        if (data.equals("next")) {
            newTxt.setText("MENU 2");
            newKb.setReplyMarkup(keyboardM2);
        } else if (data.equals(("msg"))) {
            sendText(id, "you tap button MSG");
        } else if (data.equals("back")) {
            newTxt.setText("MENU 1");
            newKb.setReplyMarkup(keyboardM1);
        }

        AnswerCallbackQuery close = AnswerCallbackQuery.builder()
                .callbackQueryId(queryId).build();

        try {
            execute(close);
            execute(newTxt);
            execute(newKb);
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
    }

    private void scream(Long id, Message msg) {
        if (msg.hasText()) {
            sendText(id, msg.getText().toUpperCase());
        } else {
            copyMessage(id, msg.getMessageId());  //We can't really scream a sticker
        }
    }

    public void copyMessage(Long who, Integer msgId) {
        CopyMessage cm = CopyMessage.builder()
                .fromChatId(who.toString())  //We copy from the user
                .chatId(who.toString())      //And send it back to him
                .messageId(msgId)            //Specifying what message
                .build();
        try {
            execute(cm);
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
    }

    public void sendText(Long who, String what) {
        SendMessage sm = SendMessage.builder()
                .chatId(who.toString())     //Who are we sending a message to
                .text(what)
                .build();        //Message content
        try {
            execute(sm);                        //Actually sending the message
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);      //Any error will be printed here
        }
    }
}
