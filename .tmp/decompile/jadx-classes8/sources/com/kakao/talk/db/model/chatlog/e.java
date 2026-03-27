package com.kakao.talk.db.model.chatlog;

import android.content.res.Resources;
import com.kakao.talk.application.App;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ContactChatLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/e;", "Lcom/kakao/talk/db/model/chatlog/c;", "<init>", "()V", "", "B", "()Ljava/lang/String;", "", "narrative", "maskSpoiler", "G0", "(ZZ)Ljava/lang/String;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e extends c {
    @Override // com.kakao.talk.db.model.chatlog.c
    public String B() {
        try {
            String string = App.I.a().getString(2132021159);
            Intrinsics.g(string);
            return string;
        } catch (Resources.NotFoundException unused) {
            return super.B();
        }
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String G0(boolean narrative, boolean maskSpoiler) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(App.I.a().getString(2132021159));
            JSONObject jSONObjectZ1 = z1();
            if (jSONObjectZ1 != null) {
                sb.append(": ");
                sb.append(jSONObjectZ1.getString("name"));
            }
            String string = sb.toString();
            Intrinsics.g(string);
            return string;
        } catch (Resources.NotFoundException unused) {
            return super.G0(narrative, maskSpoiler);
        } catch (JSONException unused2) {
            return super.G0(narrative, maskSpoiler);
        }
    }
}
