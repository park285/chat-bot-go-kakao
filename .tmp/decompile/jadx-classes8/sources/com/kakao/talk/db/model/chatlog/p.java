package com.kakao.talk.db.model.chatlog;

import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PlusChatLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\u0003R\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0011R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011R\u0016\u0010\u0019\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0011R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0006¨\u0006\u001e"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/p;", "Lcom/kakao/talk/db/model/chatlog/c;", "<init>", "()V", "", "v2", "()Ljava/lang/String;", "getUrl", "", "w2", "()I", "", "x2", "LOp/c;", "i2", "LOp/c;", "inlineMessageType", "Ljava/lang/String;", "_thumbnailUrl", "y2", "caption", "A2", "url", "B2", "I", "duration", "C2", "cid", "v1", "thumbnailUrl", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class p extends c {

    /* JADX INFO: renamed from: A2, reason: from kotlin metadata */
    public String url;

    /* JADX INFO: renamed from: B2, reason: from kotlin metadata */
    public int duration;

    /* JADX INFO: renamed from: C2, reason: from kotlin metadata */
    public String cid;

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
    public Op.c inlineMessageType = Op.c.UNDEFINED;

    /* JADX INFO: renamed from: x2, reason: from kotlin metadata */
    public String _thumbnailUrl;

    /* JADX INFO: renamed from: y2, reason: from kotlin metadata */
    public String caption;

    public final String getUrl() {
        x2();
        return this.url;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String v1() {
        x2();
        return this._thumbnailUrl;
    }

    public final String v2() {
        x2();
        return this.caption;
    }

    public final int w2() {
        x2();
        return this.duration;
    }

    public final void x2() {
        String attachment;
        if (this.inlineMessageType != Op.c.UNDEFINED || (attachment = getAttachment()) == null || attachment.length() == 0) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(attachment);
            Op.c cVarB = Op.c.INSTANCE.b(jSONObject.getInt("inlineMessageType"));
            this.inlineMessageType = cVarB;
            if (cVarB == Op.c.Text) {
                this.caption = getMessage();
                return;
            }
            this._thumbnailUrl = jSONObject.has("thumbnailUrl") ? jSONObject.getString("thumbnailUrl") : null;
            this.caption = jSONObject.has("caption") ? jSONObject.getString("caption") : null;
            this.cid = jSONObject.has("cid") ? jSONObject.getString("cid") : null;
            JSONObject jSONObject2 = jSONObject.has("inlineMessage") ? jSONObject.getJSONObject("inlineMessage") : null;
            if (jSONObject2 != null) {
                this.url = jSONObject2.getString("url");
                this.duration = jSONObject2.has("duration") ? jSONObject2.getInt("duration") : 0;
            }
        } catch (JSONException unused) {
        }
    }
}
