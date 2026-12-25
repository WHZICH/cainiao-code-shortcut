package com.qoder.cainiaocode;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;

public class MainActivity extends Activity {

    // 淘宝深链：直接唤起手淘并打开菜鸟驿站小程序的身份码页面
    private static final String DEEPLINK =
            "tbopen://m.taobao.com/tbopen/index.html?action=ali.open.nav&module=h5&h5Url="
            + "https%3A%2F%2Fpages-fast.m.taobao.com%2Fwow%2Fz%2Funiapp%2F1100410%2Flast-mile-fe"
            + "%2Fm-end-identity-code%2Fhome%3Fx-ssr%3Dtrue%26skeleton%3Dtrue%26forceThemis%3Dtrue"
            + "%26x_object_type%3Dminiapp%26x_miniapp_id%3D3000000091151181";

    // 兜底：淘宝未安装或深链失效时，用浏览器打开同一页面（页面自带唤起脚本）
    private static final String FALLBACK =
            "https://pages-fast.m.taobao.com/wow/z/uniapp/1100410/last-mile-fe/m-end-identity-code/home"
            + "?x-ssr=true&skeleton=true&forceThemis=true&x_object_type=miniapp&x_miniapp_id=3000000091151181";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(DEEPLINK)));
        } catch (ActivityNotFoundException e) {
            try {
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(FALLBACK)));
                Toast.makeText(this, "未检测到淘宝，已用浏览器打开", Toast.LENGTH_SHORT).show();
            } catch (ActivityNotFoundException e2) {
                Toast.makeText(this, "跳转失败", Toast.LENGTH_SHORT).show();
            }
        }
        finish();
    }
}
