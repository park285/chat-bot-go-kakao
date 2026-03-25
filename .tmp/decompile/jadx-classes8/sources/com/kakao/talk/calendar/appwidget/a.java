package com.kakao.talk.calendar.appwidget;

import android.content.Context;
import com.kakao.talk.application.App;
import kotlin.Metadata;

/* JADX INFO: compiled from: CalendarAppWidgetUtil.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/kakao/talk/calendar/appwidget/a;", "", "<init>", "()V", "", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {
    public static final a a = new a();

    public final void a() {
        Context contextA = App.I.a();
        contextA.sendBroadcast(CalendarWidgetProvider.INSTANCE.a(contextA));
        contextA.sendBroadcast(CalendarEventListWidgetProvider.INSTANCE.a(contextA));
    }
}
