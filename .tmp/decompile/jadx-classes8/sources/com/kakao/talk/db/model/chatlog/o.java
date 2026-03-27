package com.kakao.talk.db.model.chatlog;

import L00.H;
import L00.Z0;
import Pj.c0;
import Wu.L0;
import android.content.res.Resources;
import android.net.Uri;
import com.kakao.talk.application.App;
import com.kakao.talk.chat.media.ChatMediaUri;
import com.kakao.talk.drawer.model.DrawerKey;
import com.kakao.talk.drawer.warehouse.model.WarehouseKey;
import com.kakao.talk.drawer.warehouse.repository.api.data.ContentIdentifier;
import com.kakao.talk.util.ImageUtils;
import java.io.File;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import ry0.C2603J0;
import ry0.C2730t;
import ry0.EnumC3280a;

/* JADX INFO: compiled from: PhotoChatLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 \u00112\u00020\u00012\u00020\u00022\u00020\u0003:\u0001JB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u000fJ\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\t2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0006H\u0016¢\u0006\u0004\b,\u0010\bJ\u000f\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\tH\u0016¢\u0006\u0004\b0\u0010\u000fJ\u000f\u00102\u001a\u000201H\u0016¢\u0006\u0004\b2\u00103R\"\u00107\u001a\u00020\t8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b4\u0010,\u001a\u0004\b5\u0010\u000f\"\u0004\b6\u0010\u0012R\u0016\u00109\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u0010\bR\u0016\u0010;\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010\bR\u0011\u0010=\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b<\u0010\u000fR\u0014\u0010A\u001a\u00020>8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0014\u0010C\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010\u000fR\u0014\u0010E\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010!R\u0014\u0010G\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010\bR\u0014\u0010I\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010\u000f¨\u0006K"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/o;", "Lcom/kakao/talk/db/model/chatlog/c;", "LAu/x;", "LXv/h;", "<init>", "()V", "", "B", "()Ljava/lang/String;", "", "narrative", "maskSpoiler", "G0", "(ZZ)Ljava/lang/String;", "isExpired", "()Z", "", "x2", "(Z)V", "w2", "y2", "Lcom/kakao/talk/drawer/model/DrawerKey;", "x", "()Lcom/kakao/talk/drawer/model/DrawerKey;", "z", "LWu/L0;", "W", "()LWu/L0;", "LAu/c;", "p0", "()LAu/c;", "", "m", "()J", "LPj/c0;", "T", "()LPj/c0;", "Lcom/kakao/talk/drawer/warehouse/model/WarehouseKey;", "j0", "()Lcom/kakao/talk/drawer/warehouse/model/WarehouseKey;", "LXv/d;", "other", "o0", "(LXv/d;)Z", "Z", "Lkw/b;", "b0", "()Lkw/b;", "l0", "Lcom/kakao/talk/drawer/warehouse/repository/api/data/ContentIdentifier;", "A", "()Lcom/kakao/talk/drawer/warehouse/repository/api/data/ContentIdentifier;", "i2", "i", "q0", "bookmarked", "Q0", "contentFileKey", "u1", "thumbnailFileKey", "v2", "isExpiredKage", "Landroid/net/Uri;", "l", "()Landroid/net/Uri;", "thumbnailUri", "V", "hasThumbnail", "u", "chatId", "q", "kageToken", "S", "hasHighQuality", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class o extends c implements Au.x, Xv.h {

    /* JADX INFO: renamed from: x2, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
    public boolean bookmarked;

    /* JADX INFO: renamed from: com.kakao.talk.db.model.chatlog.o$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PhotoChatLog.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/o$a;", "", "<init>", "()V", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "", "b", "(Lcom/kakao/talk/db/model/chatlog/c;)Z", "", "mimeType", "Luq/a;", "imageFormat", "a", "(Lcom/kakao/talk/db/model/chatlog/c;Ljava/lang/String;Luq/a;)Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(c chatLog, String mimeType, EnumC3280a imageFormat) {
            Intrinsics.j(chatLog, "chatLog");
            Intrinsics.j(mimeType, "mimeType");
            Intrinsics.j(imageFormat, "imageFormat");
            if (chatLog.v() != Op.c.Photo || chatLog.get_attachmentJson() == null) {
                return false;
            }
            JSONObject jSONObject = chatLog.get_attachmentJson();
            if (iy0.s.J(jSONObject != null ? jSONObject.optString("mt") : null, mimeType, true) || iy0.s.J(Mz0.l.d(chatLog.j()), imageFormat.getExtension(), true)) {
                return true;
            }
            try {
                File fileP0 = chatLog.P0();
                return (fileP0 != null ? ImageUtils.n0(fileP0.getPath()) : null) == imageFormat;
            } catch (IOException unused) {
                return false;
            }
        }

        public final boolean b(c chatLog) {
            Intrinsics.j(chatLog, "chatLog");
            return a(chatLog, "image/gif", EnumC3280a.GIF);
        }

        public Companion() {
        }
    }

    @Override // Xv.d
    public ContentIdentifier A() {
        return new ContentIdentifier(getId(), j(), "", kw.k.MEDIA, false, (List) null, 48, (DefaultConstructorMarker) null);
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    /* JADX INFO: renamed from: B */
    public String getDisplayMessage() {
        try {
            String string = App.I.a().getString(2132021164);
            Intrinsics.g(string);
            return string;
        } catch (Resources.NotFoundException unused) {
            return super.getDisplayMessage();
        }
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String G0(boolean narrative, boolean maskSpoiler) {
        try {
            String string = App.I.a().getString(narrative ? 2132021165 : 2132021164);
            Intrinsics.g(string);
            return string;
        } catch (Resources.NotFoundException unused) {
            return super.G0(narrative, maskSpoiler);
        }
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String Q0() {
        return H.b(this, false);
    }

    public boolean S() {
        JSONObject jSONObjectZ1 = z1();
        if (jSONObjectZ1 != null) {
            return jSONObjectZ1.has("urlh") || jSONObjectZ1.has("tkh");
        }
        return false;
    }

    public c0 T() {
        return c0.PHOTO;
    }

    public boolean V() {
        return Z0.q(t1());
    }

    @Override // Au.n
    public L0 W() {
        return L0.PHOTO_VIEW;
    }

    @Override // Xv.d
    /* JADX INFO: renamed from: Z */
    public String getId() {
        return String.valueOf(getId());
    }

    @Override // Xv.d
    public kw.b b0() {
        return kw.b.IMAGE;
    }

    @Override // Au.n
    /* JADX INFO: renamed from: i, reason: from getter */
    public boolean getBookmarked() {
        return this.bookmarked;
    }

    @Override // Au.s
    public boolean isExpired() {
        C2730t c2730tD0 = C2603J0.INSTANCE.j().d0(getChatRoomId());
        if (c2730tD0 == null || !c2730tD0.H2()) {
            return App.I.a().j().i().getDrawerUserInfo().b() ? this.v.l() && this.v.d() && !Z0.q(P0()) : (IZ.Z0.a.I0(this) || this.v.l()) && !Z0.q(P0());
        }
        boolean zA = c2730tD0.B1() ? this.v.A() : true;
        return App.I.a().j().i().getDrawerUserInfo().b() ? this.v.l() && this.v.d() && zA && !Z0.q(P0()) : (IZ.Z0.a.I0(this) || this.v.l()) && zA && !Z0.q(P0());
    }

    @Override // Xv.d
    public WarehouseKey j0() {
        return new WarehouseKey(String.valueOf(getId()), getId());
    }

    public Uri l() {
        return ChatMediaUri.INSTANCE.c(this);
    }

    @Override // Xv.d
    /* JADX INFO: renamed from: l0 */
    public boolean getBookmarked() {
        return false;
    }

    @Override // Au.n, Xv.d
    /* JADX INFO: renamed from: m */
    public long getCreateAt() {
        return ((long) getCreatedAt()) * 1000;
    }

    @Override // Xv.d
    public boolean o0(Xv.d other) {
        Intrinsics.j(other, "other");
        if (!(other instanceof o)) {
            return false;
        }
        o oVar = (o) other;
        return oVar.j0() == j0() && oVar.A() == A() && oVar.getBookmarked() == getBookmarked();
    }

    @Override // Au.n
    public Au.c p0() {
        return Au.c.IMAGE;
    }

    public String q() {
        return j();
    }

    @Override // Au.n
    public void q0(boolean z) {
        this.bookmarked = z;
    }

    public long u() {
        return getChatRoomId();
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String u1() {
        return H.b(this, true);
    }

    public final boolean v2() {
        return this.v.l();
    }

    public final void w2(boolean isExpired) {
        if (this.v.d() != isExpired) {
            this.v.Y(isExpired);
            j2(true);
        }
    }

    @Override // Au.n
    public DrawerKey x() {
        return new DrawerKey(String.valueOf(getId()), getId(), getId());
    }

    public final void x2(boolean isExpired) {
        if (this.v.l() != isExpired) {
            this.v.e0(isExpired);
            j2(true);
        }
    }

    public final void y2(boolean isExpired) {
        if (this.v.A() != isExpired) {
            this.v.C0(isExpired);
            j2(true);
        }
    }

    @Override // Au.x, Xv.h
    public boolean z() {
        return INSTANCE.b(this);
    }
}
