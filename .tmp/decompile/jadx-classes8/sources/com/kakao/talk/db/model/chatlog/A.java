package com.kakao.talk.db.model.chatlog;

import com.kakao.talk.application.App;
import com.kakao.talk.db.model.PostObject;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ry0.C2603J0;

/* JADX INFO: compiled from: VoteChatLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR(\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\bR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R$\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u000e8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0012\u0010\u0010\u001a\u0004\b\u0012\u0010\u0013R(\u0010\u0017\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0016\u0010\bR0\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u000f\u0010\u001cR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u000bR\u0011\u0010!\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b \u0010\bR\u0011\u0010%\u001a\u00020\"8F¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/kakao/talk/db/model/chatlog/A;", "Lcom/kakao/talk/db/model/chatlog/c;", "<init>", "()V", "", "x0", "", "B", "()Ljava/lang/String;", "value", "i2", "Ljava/lang/String;", "w2", "postId", "", "x2", "I", "voteId", "y2", "()I", "subType", "A2", "getTitle", "title", "", "Lcom/kakao/talk/db/model/PostObject;", "B2", "Ljava/util/List;", "()Ljava/util/List;", "postObjects", "C2", "displayMessage", "v2", "legacyId", "", "z2", "()Z", "isUnknown", "P2", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class A extends c {
    public static final int Q2 = 8;

    /* JADX INFO: renamed from: A2, reason: from kotlin metadata */
    public String title;

    /* JADX INFO: renamed from: B2, reason: from kotlin metadata */
    public List<? extends PostObject> postObjects = CollectionsKt.emptyList();

    /* JADX INFO: renamed from: C2, reason: from kotlin metadata */
    public String displayMessage;

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
    public String postId;

    /* JADX INFO: renamed from: x2, reason: from kotlin metadata */
    public int voteId;

    /* JADX INFO: renamed from: y2, reason: from kotlin metadata */
    public int subType;

    @Override // com.kakao.talk.db.model.chatlog.c
    public String B() {
        String str = this.displayMessage;
        return str == null ? "" : str;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String v2() {
        return String.valueOf(this.voteId);
    }

    /* JADX INFO: renamed from: w2, reason: from getter */
    public final String getPostId() {
        return this.postId;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public void x0() {
        String attachment = getAttachment();
        if (attachment == null) {
            String message = getMessage();
            if (message == null || !StringsKt__StringsKt.z0(message)) {
                return;
            }
            this.displayMessage = App.I.a().getString(2132021299);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(attachment);
            this.title = jSONObject.optString("title", "");
            if (jSONObject.has("postId")) {
                this.postId = jSONObject.optString("postId", "");
            } else {
                this.voteId = jSONObject.optInt("voteId", 0);
            }
            this.subType = jSONObject.optInt("subtype", 0);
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
            String string = i != 1 ? i != 2 ? (i == 3 || i == 4) ? App.I.a().getString(2132019762, this.title) : this.title : App.I.a().getString(2132019757, this.title) : App.I.a().getString(2132019763, this.title);
            this.displayMessage = string;
        } catch (JSONException unused) {
        }
    }

    public final List<PostObject> x2() {
        return this.postObjects;
    }

    /* JADX INFO: renamed from: y2, reason: from getter */
    public final int getSubType() {
        return this.subType;
    }

    public final boolean z2() {
        return r.INSTANCE.g(this.postObjects);
    }
}
