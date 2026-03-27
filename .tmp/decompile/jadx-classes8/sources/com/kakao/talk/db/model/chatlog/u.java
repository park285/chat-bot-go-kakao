package com.kakao.talk.db.model.chatlog;

import L00.z0;
import com.kakao.talk.application.App;
import com.kakao.talk.db.model.PostObject;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ry0.C2603J0;

/* JADX INFO: compiled from: ScheduleChatLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR$\u0010\r\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\bR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R$\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u000e8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b\u0012\u0010\u0013R$\u0010\u0019\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\u00158\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0012\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R$\u0010\u001c\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\u00158\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R$\u0010\u001f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001d\u0010\u000b\u001a\u0004\b\u001e\u0010\bR0\u0010&\u001a\b\u0012\u0004\u0012\u00020!0 2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020!0 8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0016\u0010(\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010\u000bR\u0011\u0010)\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\bR\u0011\u0010,\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010+¨\u0006/"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/u;", "Lcom/kakao/talk/db/model/chatlog/c;", "<init>", "()V", "", "x0", "", "B", "()Ljava/lang/String;", "value", "i2", "Ljava/lang/String;", "y2", "postId", "", "x2", "I", "scheduleId", "A2", "()I", "subType", "Ljava/util/Date;", "Ljava/util/Date;", "w2", "()Ljava/util/Date;", "eventAt", "B2", "v2", "alarmAt", "C2", "getTitle", "title", "", "Lcom/kakao/talk/db/model/PostObject;", "P2", "Ljava/util/List;", "z2", "()Ljava/util/List;", "postObjects", "Q2", "displayMessage", "legacyId", "", "()Z", "isUnknown", "V2", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class u extends c {
    public static final int X2 = 8;

    /* JADX INFO: renamed from: x2, reason: from kotlin metadata */
    public int scheduleId;

    /* JADX INFO: renamed from: y2, reason: from kotlin metadata */
    public int subType;

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
    public String postId = "";

    /* JADX INFO: renamed from: A2, reason: from kotlin metadata */
    public Date eventAt = new Date(1000);

    /* JADX INFO: renamed from: B2, reason: from kotlin metadata */
    public Date alarmAt = new Date(1000);

    /* JADX INFO: renamed from: C2, reason: from kotlin metadata */
    public String title = "";

    /* JADX INFO: renamed from: P2, reason: from kotlin metadata */
    public List<? extends PostObject> postObjects = CollectionsKt.emptyList();

    /* JADX INFO: renamed from: Q2, reason: from kotlin metadata */
    public String displayMessage = "";

    /* JADX INFO: renamed from: A2, reason: from getter */
    public final int getSubType() {
        return this.subType;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    /* JADX INFO: renamed from: B, reason: from getter */
    public String getDisplayMessage() {
        return this.displayMessage;
    }

    public final boolean B2() {
        return r.INSTANCE.g(this.postObjects);
    }

    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: v2, reason: from getter */
    public final Date getAlarmAt() {
        return this.alarmAt;
    }

    /* JADX INFO: renamed from: w2, reason: from getter */
    public final Date getEventAt() {
        return this.eventAt;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public void x0() {
        String string;
        String attachment = getAttachment();
        if (attachment == null) {
            String message = getMessage();
            if (message == null || StringsKt__StringsKt.z0(message)) {
                this.displayMessage = App.I.a().getString(2132021299);
                return;
            }
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(attachment);
            long j = 1000;
            this.eventAt = new Date(jSONObject.optLong("eventAt", 0L) * j);
            this.title = jSONObject.optString("title", "");
            if (jSONObject.has("postId")) {
                this.postId = jSONObject.optString("postId", "");
            } else {
                this.scheduleId = jSONObject.optInt("scheduleId", 0);
            }
            this.subType = jSONObject.optInt("subtype", 0);
            this.alarmAt = new Date(jSONObject.optLong("alarmAt", 0L) * j);
            if (jSONObject.has("os")) {
                JSONArray jSONArray = jSONObject.getJSONArray("os");
                PostObject.Companion companion = PostObject.INSTANCE;
                Intrinsics.g(jSONArray);
                this.postObjects = companion.h(jSONArray);
            }
            if (!this.postObjects.isEmpty()) {
                this.displayMessage = r.INSTANCE.a(C2603J0.INSTANCE.j().d0(getChatRoomId()), this.postObjects).toString();
                return;
            }
            int i = this.subType;
            if (i == 1) {
                string = App.I.a().getString(2132019765, this.title);
                Intrinsics.i(string, "getString(...)");
            } else if (i == 2) {
                string = App.I.a().getString(2132019768, this.title);
                Intrinsics.g(string);
            } else if (i != 3) {
                if (i != 4) {
                    string = this.title;
                } else {
                    string = App.I.a().getString(2132019767, z0.E(this.eventAt, this.alarmAt), this.title);
                    Intrinsics.g(string);
                }
            } else if (fO.f.a.j(this.eventAt, (Date) null)) {
                string = App.I.a().getString(2132019766, this.title);
                Intrinsics.g(string);
            } else {
                string = App.I.a().getString(2132019759, this.title);
                Intrinsics.g(string);
            }
            this.displayMessage = string;
        } catch (JSONException unused) {
        }
    }

    public final String x2() {
        return String.valueOf(this.scheduleId);
    }

    /* JADX INFO: renamed from: y2, reason: from getter */
    public final String getPostId() {
        return this.postId;
    }

    public final List<PostObject> z2() {
        return this.postObjects;
    }
}
