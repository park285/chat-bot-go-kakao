package com.kakao.talk.db.model.chatlog;

import FK.I;
import android.content.res.Resources;
import com.kakao.talk.application.App;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UndefinedChatLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0003R\u0013\u0010\f\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/x;", "Lcom/kakao/talk/db/model/chatlog/c;", "<init>", "()V", "", "B", "()Ljava/lang/String;", "", "w2", "LFK/I$a;", "v2", "()LFK/I$a;", "myRevisionInfo", "i2", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class x extends c {
    public static I x2;
    public static int y2;

    static {
        HU.f fVar = HU.f.a;
        y2 = fVar.u1();
        x2 = fVar.t1();
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String B() {
        try {
            String string = App.I.a().getResources().getString(2132021384);
            Intrinsics.g(string);
            return string;
        } catch (Resources.NotFoundException unused) {
            return "Unsupported";
        }
    }

    public final I.a v2() {
        w2();
        I i = x2;
        if (i != null) {
            return i.a(getType());
        }
        return null;
    }

    public final void w2() {
        I i;
        HU.f fVar = HU.f.a;
        if (fVar.u1() <= y2 || (i = x2) == null) {
            return;
        }
        synchronized (i) {
            y2 = fVar.u1();
            x2 = fVar.t1();
            Unit unit = Unit.a;
        }
    }
}
