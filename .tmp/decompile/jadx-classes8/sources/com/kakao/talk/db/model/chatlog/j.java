package com.kakao.talk.db.model.chatlog;

import com.kakao.talk.application.App;
import com.kakao.talk.bubble.location.LocationAttachment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: LocationChatLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u0003R\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0006\"\u0004\b\u0016\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/j;", "Lcom/kakao/talk/db/model/chatlog/c;", "<init>", "()V", "", "B", "()Ljava/lang/String;", "", "narrative", "maskSpoiler", "G0", "(ZZ)Ljava/lang/String;", "", "x0", "Lcom/kakao/talk/bubble/location/LocationAttachment;", "i2", "Lcom/kakao/talk/bubble/location/LocationAttachment;", "w2", "()Lcom/kakao/talk/bubble/location/LocationAttachment;", "y2", "(Lcom/kakao/talk/bubble/location/LocationAttachment;)V", "locationAttachment", "x2", "Ljava/lang/String;", "v2", "(Ljava/lang/String;)V", "googleStaticMapUri", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class j extends c {

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
    public LocationAttachment locationAttachment;

    /* JADX INFO: renamed from: x2, reason: from kotlin metadata */
    public String googleStaticMapUri;

    @Override // com.kakao.talk.db.model.chatlog.c
    public String B() {
        String strL = w2().l(false);
        if (strL != null) {
            return strL;
        }
        String string = App.I.a().getString(2132026170);
        Intrinsics.i(string, "getString(...)");
        return string;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String G0(boolean narrative, boolean maskSpoiler) {
        StringBuilder sb = new StringBuilder();
        sb.append(App.I.a().getString(2132026170));
        sb.append(": ");
        String title = w2().getTitle();
        sb.append((title == null || StringsKt__StringsKt.z0(title)) ? w2().getAddress() : w2().getTitle());
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: v2, reason: from getter */
    public final String getGoogleStaticMapUri() {
        return this.googleStaticMapUri;
    }

    public final LocationAttachment w2() {
        LocationAttachment locationAttachment = this.locationAttachment;
        if (locationAttachment != null) {
            return locationAttachment;
        }
        Intrinsics.B("locationAttachment");
        return null;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public void x0() {
        String attachment = getAttachment();
        if (attachment == null || StringsKt__StringsKt.z0(attachment)) {
            return;
        }
        try {
            y2(new LocationAttachment(new JSONObject(attachment)));
        } catch (JSONException unused) {
        }
    }

    public final void x2(String str) {
        this.googleStaticMapUri = str;
    }

    public final void y2(LocationAttachment locationAttachment) {
        Intrinsics.j(locationAttachment, "<set-?>");
        this.locationAttachment = locationAttachment;
    }
}
