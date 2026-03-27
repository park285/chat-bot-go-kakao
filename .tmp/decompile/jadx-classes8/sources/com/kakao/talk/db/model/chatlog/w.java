package com.kakao.talk.db.model.chatlog;

import L00.H;
import RP.c;
import com.kakao.talk.net.retrofit.service.newscrap.model.ScrapMessagePreviewResponse;
import jp.C2844b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import ry0.C2603J0;
import ry0.C2730t;
import zf.i0;
import zf.p1;

/* JADX INFO: compiled from: TextChatLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0006\u0010\u0003J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0013\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u0012R$\u0010\u001a\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u001e\u001a\u0004\u0018\u00010\u00148\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019R\"\u0010!\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u000f\u001a\u0004\b\u001f\u0010\t\"\u0004\b \u0010\u0012R(\u0010'\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010\"8F@BX\u0086\u000e¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b%\u0010&R\u0011\u0010)\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b(\u0010\tR\u0011\u0010*\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\tR\u0016\u0010,\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\u0017¨\u0006-"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/w;", "Lcom/kakao/talk/db/model/chatlog/c;", "<init>", "()V", "", "x0", "F1", "", "B2", "()Z", "Lzf/i0;", "target", "F", "(Lzf/i0;)Z", "i2", "Z", "w2", "setShowOnlyScrap", "(Z)V", "showOnlyScrap", "", "x2", "Ljava/lang/String;", "()Ljava/lang/String;", "setToken", "(Ljava/lang/String;)V", "token", "y2", "getPath", "A2", "path", "getSd", "setSd", "sd", "LIp/a;", "value", "LIp/a;", "v2", "()LIp/a;", "feedType", "z2", "isScrapReady", "isScrapLoading", "Q0", "contentFileKey", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class w extends c {

    /* JADX INFO: renamed from: A2, reason: from kotlin metadata */
    public boolean sd;

    /* JADX INFO: renamed from: B2, reason: from kotlin metadata */
    public Ip.a feedType;

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
    public boolean showOnlyScrap;

    /* JADX INFO: renamed from: x2, reason: from kotlin metadata */
    public String token;

    /* JADX INFO: renamed from: y2, reason: from kotlin metadata */
    public String path;

    public void A2(String str) {
        this.path = str;
    }

    public final boolean B2() {
        if (!p1.a.M()) {
            return false;
        }
        C2730t c2730tD0 = C2603J0.INSTANCE.j().d0(getChatRoomId());
        if (c2730tD0 != null && C2844b.u(c2730tD0.y1())) {
            return false;
        }
        RP.c cVarO1 = o1();
        return cVarO1.c() && !cVarO1.f();
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public boolean F(i0 target) {
        Intrinsics.j(target, "target");
        Ip.a aVarV2 = v2();
        if (aVarV2 == Ip.a.LEAVE || aVarV2 == Ip.a.SECRET_LEAVE || aVarV2 == Ip.a.OPENLINK_JOIN || aVarV2 == Ip.a.OPENLINK_HAND_OVER_HOST || v() == Op.c.LostChatLogsFeed) {
            return false;
        }
        return super.F(target);
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public void F1() {
        this.showOnlyScrap = o1().m();
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String Q0() {
        return (getType() == Op.c.Text.getValue() && A1()) ? H.b(this, false) : super.Q0();
    }

    public final Ip.a v2() {
        if (v() == Op.c.Feed && this.feedType == null) {
            this.feedType = Ip.a.INSTANCE.d(getMessage());
        }
        return this.feedType;
    }

    /* JADX INFO: renamed from: w2, reason: from getter */
    public final boolean getShowOnlyScrap() {
        return this.showOnlyScrap;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public void x0() {
        JSONObject jSONObjectZ1 = z1();
        if (jSONObjectZ1 == null) {
            return;
        }
        this.token = jSONObjectZ1.optString("k");
        A2(jSONObjectZ1.optString("path"));
        this.sd = jSONObjectZ1.optBoolean("sd");
    }

    /* JADX INFO: renamed from: x2, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    public final boolean y2() {
        return (!B2() || RP.c.g.b(this) || this.v.x()) ? false : true;
    }

    public final boolean z2() {
        ScrapMessagePreviewResponse universalScrapData;
        if (B2() && (universalScrapData = getUniversalScrapData()) != null && !LP.b.a(universalScrapData)) {
            c.a aVar = RP.c.g;
            if (aVar.b(this) && aVar.c(this) && !this.v.x()) {
                return true;
            }
        }
        return false;
    }
}
