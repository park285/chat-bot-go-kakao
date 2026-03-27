package ry0;

import Wu.L0;
import com.kakao.talk.drawer.model.DrawerKey;
import com.kakao.talk.drawer.model.c;
import cs.I;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r50.j;

/* JADX INFO: renamed from: gs.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: UrlLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 R2\u00020\u0001:\u0001SB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ9\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0002H\u0016¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010$R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010&\u001a\u0004\b)\u0010$R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010&\u001a\u0004\b+\u0010$R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u0015R$\u00102\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b0\u0010-\u001a\u0004\b1\u0010\u0015R\"\u0010\u000b\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010\f\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b-\u00104\u001a\u0004\b9\u00106\"\u0004\b:\u00108R\"\u0010\r\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b&\u00104\u001a\u0004\b;\u00106\"\u0004\b<\u00108R\"\u0010\u000e\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b=\u00104\u001a\u0004\b>\u00106\"\u0004\b?\u00108R$\u0010\u0010\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020\u000f8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\"\u0010H\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010-\u001a\u0004\bE\u0010\u0015\"\u0004\bF\u0010GR\"\u0010M\u001a\u00020\u000f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bI\u0010A\u001a\u0004\bJ\u0010C\"\u0004\bK\u0010LR\u0014\u0010Q\u001a\u00020N8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bO\u0010P¨\u0006T"}, d2 = {"Lgs/o;", "Lcom/kakao/talk/drawer/model/c;", "", "chatLogId", "chatRoomId", "userId", "", "createdAt", "<init>", "(JJJI)V", "", "url", "title", "description", "imageUrl", "", "isSuspected", "", "p", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/kakao/talk/drawer/model/DrawerKey;", "x", "()Lcom/kakao/talk/drawer/model/DrawerKey;", "LWu/L0;", "W", "()LWu/L0;", "LAu/c;", "p0", "()LAu/c;", "m", "()J", "C", "J", "d", "D", "e", "E", "l", "F", "I", "f", "value", "G", "h", "type", "H", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "s", "(Ljava/lang/String;)V", "getTitle", "r", "getDescription", "n", "K", "c", "o", "L", "Z", "P", "()Z", "M", "g", "q", "(I)V", "scrapStatus", "N", "i", "q0", "(Z)V", "bookmarked", "Lcom/kakao/talk/drawer/model/c$a;", "getStatus", "()Lcom/kakao/talk/drawer/model/c$a;", "status", "O", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2554o implements c {

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int P = 8;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final long chatLogId;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final long chatRoomId;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final long userId;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final int createdAt;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public int type;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public String url = "";

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public String title = "";

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public String description = "";

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public String imageUrl = "";

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public boolean isSuspected;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public int scrapStatus;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public boolean bookmarked;

    /* JADX INFO: renamed from: gs.o$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: UrlLog.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lgs/o$a;", "", "<init>", "()V", "Lcs/I;", "entity", "Lgs/o;", "a", "(Lcs/I;)Lgs/o;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C2554o a(I entity) throws Exception {
            Intrinsics.j(entity, "entity");
            C2554o c2554o = new C2554o(j.d(entity.getChatLogId(), 0L), j.d(entity.getChatId(), 0L), j.d(entity.getUserId(), 0L), j.c(entity.getCreatedAt(), 0));
            String strJ = entity.getUrl();
            if (strJ == null) {
                strJ = "";
            }
            c2554o.s(strJ);
            c2554o.type = j.c(entity.getType(), 0);
            String strH = entity.getTitle();
            if (strH == null) {
                strH = "";
            }
            c2554o.r(strH);
            String strD = entity.getDescription();
            if (strD == null) {
                strD = "";
            }
            c2554o.n(strD);
            String strE = entity.getImageUrl();
            c2554o.o(strE != null ? strE : "");
            Boolean boolG = entity.getSuspected();
            c2554o.isSuspected = boolG != null ? boolG.booleanValue() : false;
            c2554o.q(j.c(entity.getScrapStatus(), 0));
            return c2554o;
        }

        public Companion() {
        }
    }

    public C2554o(long j, long j2, long j3, int i) {
        this.chatLogId = j;
        this.chatRoomId = j2;
        this.userId = j3;
        this.createdAt = i;
    }

    @Override // com.kakao.talk.drawer.model.c
    /* JADX INFO: renamed from: P, reason: from getter */
    public boolean getIsSuspected() {
        return this.isSuspected;
    }

    @Override // Au.n
    public L0 W() {
        return L0.LINK_VIEW;
    }

    @Override // com.kakao.talk.drawer.model.c
    /* JADX INFO: renamed from: c, reason: from getter */
    public String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getChatLogId() {
        return this.chatLogId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getChatRoomId() {
        return this.chatRoomId;
    }

    public boolean equals(Object other) {
        if (other instanceof C2554o) {
            C2554o c2554o = (C2554o) other;
            if (this.chatLogId == c2554o.chatLogId && this.chatRoomId == c2554o.chatRoomId) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getScrapStatus() {
        return this.scrapStatus;
    }

    @Override // com.kakao.talk.drawer.model.c
    public String getDescription() {
        return this.description;
    }

    @Override // com.kakao.talk.drawer.model.c
    public c.a getStatus() {
        int i = this.scrapStatus;
        return i != 0 ? i != 1 ? c.a.FAILED : c.a.SUCCESS : c.a.NONE;
    }

    @Override // com.kakao.talk.drawer.model.c
    public String getTitle() {
        return this.title;
    }

    @Override // com.kakao.talk.drawer.model.c
    public String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        long j = this.chatLogId;
        int i = (527 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.chatRoomId;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    @Override // Au.n
    /* JADX INFO: renamed from: i, reason: from getter */
    public boolean getBookmarked() {
        return this.bookmarked;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final long getUserId() {
        return this.userId;
    }

    @Override // Au.n, Xv.d
    public long m() {
        return ((long) this.createdAt) * 1000;
    }

    public void n(String str) {
        Intrinsics.j(str, "<set-?>");
        this.description = str;
    }

    public void o(String str) {
        Intrinsics.j(str, "<set-?>");
        this.imageUrl = str;
    }

    public final void p(String url, String title, String description, String imageUrl, boolean isSuspected) {
        Intrinsics.j(url, "url");
        Intrinsics.j(title, "title");
        s(url);
        r(title);
        if (description == null) {
            description = "";
        }
        n(description);
        if (imageUrl == null) {
            imageUrl = "";
        }
        o(imageUrl);
        this.isSuspected = isSuspected;
    }

    @Override // Au.n
    public Au.c p0() {
        return Au.c.LINK;
    }

    public final void q(int i) {
        this.scrapStatus = i;
    }

    @Override // Au.n
    public void q0(boolean z) {
        this.bookmarked = z;
    }

    public void r(String str) {
        Intrinsics.j(str, "<set-?>");
        this.title = str;
    }

    public void s(String str) {
        Intrinsics.j(str, "<set-?>");
        this.url = str;
    }

    @Override // Au.n
    public DrawerKey x() {
        String strValueOf = String.valueOf(this.chatLogId);
        long j = this.chatLogId;
        return new DrawerKey(strValueOf, j, j);
    }
}
