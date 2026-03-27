package com.kakao.talk.db.model.chatlog;

import Au.H;
import L00.Z0;
import Pj.c0;
import Wu.L0;
import XK.g;
import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import com.kakao.talk.application.App;
import com.kakao.talk.chat.media.ChatMediaUri;
import com.kakao.talk.drawer.model.DrawerKey;
import com.kakao.talk.drawer.warehouse.model.WarehouseKey;
import com.kakao.talk.drawer.warehouse.repository.api.data.ContentIdentifier;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import ry0.C2603J0;
import ry0.C2730t;

/* JADX INFO: compiled from: VideoChatLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u001a\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u0019J\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\t2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0006H\u0016¢\u0006\u0004\b2\u0010\bJ\u000f\u00104\u001a\u000203H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\tH\u0016¢\u0006\u0004\b6\u0010\u0016J\u000f\u00108\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109R\"\u0010=\u001a\u00020\t8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b:\u00102\u001a\u0004\b;\u0010\u0016\"\u0004\b<\u0010\u0019R\u0017\u0010@\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b>\u00102\u001a\u0004\b?\u0010\u0016R\u0011\u0010A\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b>\u0010\u0016R\u0016\u0010C\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010\bR\u0016\u0010E\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010\bR\u0016\u0010I\u001a\u0004\u0018\u00010F8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0013\u0010K\u001a\u0004\u0018\u00010F8F¢\u0006\u0006\u001a\u0004\bJ\u0010HR$\u0010P\u001a\u00020%2\u0006\u0010L\u001a\u00020%8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bM\u0010'\"\u0004\bN\u0010OR\u0014\u0010T\u001a\u00020Q8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bR\u0010SR\u0014\u0010V\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bU\u0010\u0016R\u0014\u0010X\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bW\u0010'R\u0014\u0010Z\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bY\u0010\bR\u0014\u0010\\\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b[\u0010\u0016¨\u0006]"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/z;", "Lcom/kakao/talk/db/model/chatlog/c;", "LAu/H;", "LXv/k;", "<init>", "()V", "", "B", "()Ljava/lang/String;", "", "narrative", "maskSpoiler", "G0", "(ZZ)Ljava/lang/String;", "", "w", "()I", "duration", "", "B2", "(I)V", "E2", "()Z", "isExpired", "C2", "(Z)V", "z2", "D2", "Lcom/kakao/talk/drawer/model/DrawerKey;", "x", "()Lcom/kakao/talk/drawer/model/DrawerKey;", "LWu/L0;", "W", "()LWu/L0;", "LAu/c;", "p0", "()LAu/c;", "", "m", "()J", "LPj/c0;", "T", "()LPj/c0;", "Lcom/kakao/talk/drawer/warehouse/model/WarehouseKey;", "j0", "()Lcom/kakao/talk/drawer/warehouse/model/WarehouseKey;", "LXv/d;", "other", "o0", "(LXv/d;)Z", "Z", "Lkw/b;", "b0", "()Lkw/b;", "l0", "Lcom/kakao/talk/drawer/warehouse/repository/api/data/ContentIdentifier;", "A", "()Lcom/kakao/talk/drawer/warehouse/repository/api/data/ContentIdentifier;", "i2", "i", "q0", "bookmarked", "x2", "y2", "isExpiredKage", "isDownloading", "Q0", "contentFileKey", "u1", "thumbnailFileKey", "Ljava/io/File;", "P0", "()Ljava/io/File;", "contentFile", "w2", "videoLocalFileIfExists", "videoFileLength", "v2", "A2", "(J)V", "drawerRestoredVideoSize", "Landroid/net/Uri;", "l", "()Landroid/net/Uri;", "thumbnailUri", "V", "hasThumbnail", "u", "chatId", "q", "kageToken", "S", "hasHighQuality", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class z extends c implements H, Xv.k {

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
    public boolean bookmarked;

    /* JADX INFO: renamed from: x2, reason: from kotlin metadata */
    public final boolean isExpiredKage = this.v.l();

    @Override // Xv.d
    public ContentIdentifier A() {
        return new ContentIdentifier(getId(), j(), "", kw.k.MEDIA, false, (List) null, 48, (DefaultConstructorMarker) null);
    }

    public final void A2(long j) {
        this.v.Z(j);
        d.a.k2(this);
        IZ.B.x0().O1(this);
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    /* JADX INFO: renamed from: B */
    public String getDisplayMessage() {
        try {
            String string = App.I.a().getString(2132021169);
            Intrinsics.g(string);
            return string;
        } catch (Resources.NotFoundException unused) {
            return super.getDisplayMessage();
        }
    }

    public final void B2(int duration) {
        JSONObject jSONObject = get_attachmentJson();
        if (jSONObject != null) {
            try {
                jSONObject.put("d", duration);
                f2(jSONObject.toString());
            } catch (JSONException unused) {
            }
        }
    }

    public final void C2(boolean isExpired) {
        if (this.v.l() != isExpired) {
            this.v.e0(isExpired);
            j2(true);
        }
    }

    public final void D2(boolean isExpired) {
        if (this.v.A() != isExpired) {
            this.v.C0(isExpired);
            j2(true);
        }
    }

    @SuppressLint({"NewApi"})
    public final boolean E2() {
        String absolutePath;
        if (w() > 0) {
            return false;
        }
        File fileP0 = P0();
        if (Z0.q(fileP0)) {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            if (fileP0 != null) {
                try {
                    absolutePath = fileP0.getAbsolutePath();
                } catch (Exception unused) {
                }
            } else {
                absolutePath = null;
            }
            mediaMetadataRetriever.setDataSource(absolutePath);
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
            if (strExtractMetadata == null) {
                throw new NumberFormatException();
            }
            int i = Integer.parseInt(strExtractMetadata);
            if (i > 0) {
                B2(i / 1000);
                return true;
            }
        }
        return false;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String G0(boolean narrative, boolean maskSpoiler) {
        try {
            String string = App.I.a().getString(narrative ? 2132021170 : 2132021169);
            Intrinsics.g(string);
            return string;
        } catch (Resources.NotFoundException unused) {
            return super.G0(narrative, maskSpoiler);
        }
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public File P0() {
        File fileW2 = w2();
        return fileW2 == null ? super.P0() : fileW2;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String Q0() {
        return L00.H.b(this, false);
    }

    public boolean S() {
        JSONObject jSONObjectZ1 = z1();
        if (jSONObjectZ1 != null) {
            return jSONObjectZ1.has("urlh") || jSONObjectZ1.has("tkh");
        }
        return false;
    }

    public c0 T() {
        return c0.VIDEO;
    }

    public boolean V() {
        return Z0.q(t1());
    }

    @Override // Au.n
    public L0 W() {
        return L0.VIDEO_VIEW;
    }

    @Override // Xv.d
    /* JADX INFO: renamed from: Z */
    public String getId() {
        return String.valueOf(getId());
    }

    @Override // Xv.d
    public kw.b b0() {
        return kw.b.VIDEO;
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
        if (!(other instanceof z)) {
            return false;
        }
        z zVar = (z) other;
        return zVar.j0() == j0() && zVar.A() == A() && zVar.getBookmarked() == getBookmarked();
    }

    @Override // Au.n
    public Au.c p0() {
        return Au.c.VIDEO;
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
        return L00.H.b(this, true);
    }

    public final long v2() {
        try {
            if (this.v.B("drawerRestoredVideoSize")) {
                return this.v.e();
            }
            return 0L;
        } catch (Exception unused) {
            return 0L;
        }
    }

    @Override // Au.H, Xv.k
    public int w() {
        try {
            JSONObject jSONObject = get_attachmentJson();
            if (jSONObject == null || !jSONObject.has("d")) {
                return 0;
            }
            return jSONObject.getInt("d");
        } catch (Exception unused) {
            return 0;
        }
    }

    public final File w2() {
        if (!HU.c.a.r()) {
            return null;
        }
        String strM = this.v.m();
        long jN = this.v.n();
        if (!StringsKt__StringsKt.z0(strM) && jN != 0) {
            File file = new File(strM);
            if (Z0.q(file) && file.length() == jN) {
                return file;
            }
        }
        return null;
    }

    @Override // Au.n
    public DrawerKey x() {
        return new DrawerKey(String.valueOf(getId()), getId(), getId());
    }

    public final boolean x2() {
        String strJ = j();
        if (strJ.length() > 0) {
            XK.n nVar = XK.n.a;
            boolean zP = nVar.P(strJ);
            g.a aVarE = nVar.E(strJ);
            if (zP && aVarE != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: y2, reason: from getter */
    public final boolean getIsExpiredKage() {
        return this.isExpiredKage;
    }

    public final void z2(boolean isExpired) {
        if (this.v.d() != isExpired) {
            this.v.Y(isExpired);
            j2(true);
        }
    }
}
