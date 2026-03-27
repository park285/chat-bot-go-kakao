package com.kakao.talk.commerce.base;

import L00.y0;
import android.content.Context;
import android.util.AttributeSet;
import com.kakao.talk.widget.CustomWebView;
import iy0.l;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BaseCommerceWebView.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/kakao/talk/commerce/base/BaseCommerceWebView;", "Lcom/kakao/talk/widget/CustomWebView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "schemeId", "jsonPayload", "", "b", "(Ljava/lang/String;Ljava/lang/String;)V", "eventName", "c", "(Ljava/lang/String;)V", "d", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BaseCommerceWebView extends CustomWebView {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BaseCommerceWebView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(String schemeId, String jsonPayload) {
        Intrinsics.j(schemeId, "schemeId");
        Intrinsics.j(jsonPayload, "jsonPayload");
        y0.a.c(schemeId);
        evaluateJavascript(l.m("\n                webview.commerce.callback(\"" + schemeId + "\", " + jsonPayload + ")\n            "), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(String eventName) {
        Intrinsics.j(eventName, "eventName");
        y0.a.c(eventName);
        evaluateJavascript(l.m("\n                webview.commerce.emitEvent(\"" + eventName + "\")\n        "), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(String eventName, String jsonPayload) {
        Intrinsics.j(eventName, "eventName");
        Intrinsics.j(jsonPayload, "jsonPayload");
        y0.a.c(eventName);
        evaluateJavascript(l.m("\n                webview.commerce.emitEvent(\"" + eventName + "\", " + jsonPayload + ")\n        "), null);
    }

    public /* synthetic */ BaseCommerceWebView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public BaseCommerceWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.j(context, "context");
        setFocusable(true);
        setFocusableInTouchMode(true);
    }
}
