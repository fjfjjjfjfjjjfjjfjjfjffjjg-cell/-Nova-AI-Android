package com.novaai.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.content.Context;
import android.widget.*;

public class MainActivity extends Activity {

    LinearLayout chat;
    EditText input;
    ScrollView scroll;

    int bg = Color.rgb(33, 33, 33);
    int panel = Color.rgb(48, 48, 48);
    int green = Color.rgb(16, 163, 127);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(bg);
        getWindow().setNavigationBarColor(bg);
        getWindow().getDecorView().setSystemUiVisibility(0);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(bg);

        LinearLayout header = new LinearLayout(this);
        header.setGravity(Gravity.CENTER_VERTICAL);
        header.setPadding(18, 12, 18, 12);

        TextView title = new TextView(this);
        title.setText("✦ Nova AI");
        title.setTextColor(Color.WHITE);
        title.setTextSize(22);
        title.setTypeface(null, Typeface.BOLD);

        TextView status = new TextView(this);
        status.setText("  • Trợ lý AI của bạn");
        status.setTextColor(Color.LTGRAY);
        status.setTextSize(12);

        header.addView(title);
        header.addView(status);
        root.addView(header);

        scroll = new ScrollView(this);
        chat = new LinearLayout(this);
        chat.setOrientation(LinearLayout.VERTICAL);
        chat.setPadding(16, 16, 16, 16);

        TextView welcome = new TextView(this);
        welcome.setText(
            "Xin chào! Mình là Nova AI.\n\n" +
            "Mình có thể giúp bạn học tập, viết code " +
            "và khám phá kiến thức mới."
        );
        welcome.setTextColor(Color.WHITE);
        welcome.setTextSize(18);
        welcome.setPadding(18, 18, 18, 18);
        welcome.setBackgroundColor(panel);

        chat.addView(welcome);
        scroll.addView(chat);

        root.addView(scroll, new LinearLayout.LayoutParams(
            -1, 0, 1
        ));

        LinearLayout bottom = new LinearLayout(this);
        bottom.setOrientation(LinearLayout.VERTICAL);
        bottom.setPadding(12, 8, 12, 12);

        LinearLayout row = new LinearLayout(this);
        row.setGravity(Gravity.CENTER_VERTICAL);

        input = new EditText(this);
        input.setHint("Nhập câu hỏi...");
        input.setTextColor(Color.WHITE);
        input.setHintTextColor(Color.LTGRAY);
        input.setTextSize(16);
        input.setSingleLine(false);
        input.setMaxLines(4);
        input.setPadding(16, 12, 16, 12);
        input.setBackgroundColor(panel);

        Button send = new Button(this);
        send.setText("Gửi");
        send.setTextColor(Color.WHITE);
        send.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(green)
        );

        row.addView(input, new LinearLayout.LayoutParams(
            0, -2, 1
        ));

        row.addView(send, new LinearLayout.LayoutParams(
            -2, -2
        ));

        bottom.addView(row);
        root.addView(bottom);

        setContentView(root);

        send.setOnClickListener(v -> sendMessage());
    }

    void sendMessage() {
        String text = input.getText().toString().trim();

        if (text.isEmpty()) return;

        addMessage("Bạn", text);

        input.setText("");

        addMessage(
            "Nova AI",
            "Mình đã nhận được câu hỏi của bạn! " +
            "Chúng ta sẽ kết nối AI ở bước tiếp theo."
        );

        InputMethodManager imm =
            (InputMethodManager) getSystemService(
                Context.INPUT_METHOD_SERVICE
            );

        imm.hideSoftInputFromWindow(input.getWindowToken(), 0);
    }

    void addMessage(String name, String message) {
        TextView bubble = new TextView(this);

        bubble.setText(name + "\n\n" + message);
        bubble.setTextColor(Color.WHITE);
        bubble.setTextSize(16);
        bubble.setPadding(16, 14, 16, 14);
        bubble.setBackgroundColor(panel);

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(-1, -2);

        params.setMargins(0, 0, 0, 12);

        chat.addView(bubble, params);

        scroll.post(() -> scroll.fullScroll(View.FOCUS_DOWN));
    }
          }
