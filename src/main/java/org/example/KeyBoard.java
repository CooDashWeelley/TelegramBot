package org.example;

import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;

import java.util.List;

public class KeyBoard {
    private InlineKeyboardButton next = InlineKeyboardButton.builder()          //кнопка некс
            .text("Next").callbackData("next")
            .build();

    private InlineKeyboardButton msg = InlineKeyboardButton.builder()          //кнопка некс
            .text("MSG").callbackData("msg")
            .build();

    private InlineKeyboardButton back = InlineKeyboardButton.builder()          //кнопка бек
            .text("Back").callbackData("back")
            .build();

    private InlineKeyboardButton url = InlineKeyboardButton.builder()           //кнопка юрл
            .text("Tutorial")
            .url("https://core.telegram.org/bots/api")
            .build();

    public InlineKeyboardMarkup keyboardM1 = InlineKeyboardMarkup.builder()        //клавиатура1 с одной кнопкой
            .keyboardRow(List.of(next))
            .keyboardRow(List.of(msg))
            .build();

    public InlineKeyboardMarkup keyboardM2 = InlineKeyboardMarkup.builder()        //клавиатура2 с  2 кнопками
            .keyboardRow(List.of(back))
            .keyboardRow(List.of(url))
            .build();
}
