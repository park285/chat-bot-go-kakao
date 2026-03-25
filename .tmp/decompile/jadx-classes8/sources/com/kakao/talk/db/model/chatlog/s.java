package com.kakao.talk.db.model.chatlog;

import android.content.res.Resources;
import com.kakao.talk.application.App;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ProfileChatLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\u0003R$\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t8\u0006@BX\u0086.¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/s;", "Lcom/kakao/talk/db/model/chatlog/c;", "<init>", "()V", "", "B", "()Ljava/lang/String;", "", "x0", "Lmn/a;", "value", "i2", "Lmn/a;", "v2", "()Lmn/a;", "profileAttachment", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class s extends c {

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
    public mn.a profileAttachment;

    @Override // com.kakao.talk.db.model.chatlog.c
    public String B() {
        try {
            String string = App.I.a().getString(2132025650);
            Intrinsics.g(string);
            return string;
        } catch (Resources.NotFoundException unused) {
            return super.B();
        }
    }

    public final mn.a v2() {
        mn.a aVar = this.profileAttachment;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.B("profileAttachment");
        return null;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public void x0() {
        String attachment = getAttachment();
        if (attachment == null || StringsKt__StringsKt.z0(attachment)) {
            return;
        }
        try {
            this.profileAttachment = new mn.a(new JSONObject(attachment));
        } catch (JSONException unused) {
        }
    }
}
