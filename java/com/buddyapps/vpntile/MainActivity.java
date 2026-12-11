package com.buddyapps.vpntile;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity {

    private int dp(float v) {
        return (int) (v * getResources().getDisplayMetrics().density);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(20), dp(20), dp(20));

        TextView title = new TextView(this);
        title.setText("Плитка VPN в шторке");
        title.setTextSize(22);
        title.setPadding(0, 0, 0, dp(10));
        root.addView(title);

        TextView look = new TextView(this);
        look.setText("Так она выглядит в шторке:");
        look.setTextSize(14);
        look.setPadding(0, 0, 0, dp(8));
        root.addView(look);

        // A small mock of the quick settings panel with the tile on it.
        LinearLayout panel = new LinearLayout(this);
        panel.setOrientation(LinearLayout.HORIZONTAL);
        panel.setGravity(Gravity.CENTER_VERTICAL);
        panel.setPadding(dp(16), dp(14), dp(16), dp(14));
        GradientDrawable panelBg = new GradientDrawable();
        panelBg.setColor(0xFF12151C);
        panelBg.setCornerRadius(dp(26));
        panel.setBackground(panelBg);

        LinearLayout tile = new LinearLayout(this);
        tile.setOrientation(LinearLayout.VERTICAL);
        tile.setGravity(Gravity.CENTER_HORIZONTAL);

        FrameLayout box = new FrameLayout(this);
        GradientDrawable boxBg = new GradientDrawable();
        boxBg.setColor(0x33FFFFFF);
        boxBg.setCornerRadius(dp(18));
        box.setBackground(boxBg);
        LinearLayout.LayoutParams boxLp = new LinearLayout.LayoutParams(dp(56), dp(56));
        boxLp.gravity = Gravity.CENTER_HORIZONTAL;
        box.setLayoutParams(boxLp);

        ImageView icon = new ImageView(this);
        icon.setImageResource(R.drawable.ic_tile_vpn);
        icon.setColorFilter(Color.WHITE);
        FrameLayout.LayoutParams iconLp = new FrameLayout.LayoutParams(dp(28), dp(28));
        iconLp.gravity = Gravity.CENTER;
        icon.setLayoutParams(iconLp);
        box.addView(icon);
        tile.addView(box);

        TextView tileLabel = new TextView(this);
        tileLabel.setText("VPN");
        tileLabel.setTextSize(12);
        tileLabel.setTextColor(0xFFE6E9EF);
        tileLabel.setGravity(Gravity.CENTER_HORIZONTAL);
        tileLabel.setPadding(0, dp(6), 0, 0);
        tile.addView(tileLabel);

        panel.addView(tile);

        TextView panelNote = new TextView(this);
        panelNote.setText("   рядом с Wi-Fi\n   и мобильным интернетом");
        panelNote.setTextSize(13);
        panelNote.setTextColor(0xFF9AA3B2);
        panel.addView(panelNote);

        LinearLayout.LayoutParams panelLp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        panelLp.setMargins(0, 0, 0, dp(16));
        root.addView(panel, panelLp);

        TextView info = new TextView(this);
        info.setText("Нажатие на плитку открывает «Настройки VPN» — страницу со списком КП БС, ByeByeDPI, Nova и Psiphon.");
        info.setTextSize(15);
        root.addView(info);

        TextView how = new TextView(this);
        how.setText("\nКак добавить в шторку:\n1. Потяните шторку уведомлений вниз.\n2. Нажмите карандаш (изменить плитки).\n3. Найдите в списке «VPN» и перетащите её наверх.");
        how.setTextSize(15);
        how.setPadding(0, dp(16), 0, dp(16));
        root.addView(how);

        Button open = new Button(this);
        open.setText("Открыть настройки VPN");
        open.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(Settings.ACTION_VPN_SETTINGS));
            }
        });
        root.addView(open);

        Button close = new Button(this);
        close.setText("Готово");
        close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        root.addView(close);

        ScrollView scroll = new ScrollView(this);
        scroll.addView(root);
        setContentView(scroll);
    }
}
