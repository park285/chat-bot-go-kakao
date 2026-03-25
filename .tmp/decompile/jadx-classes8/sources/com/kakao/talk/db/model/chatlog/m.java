package com.kakao.talk.db.model.chatlog;

import IZ.Z0;
import L00.H;
import L00.a1;
import Pj.c0;
import Qy0.R0;
import Qy0.S;
import Qy0.X;
import Qy0.e0;
import Ry0.b;
import Ry0.e;
import Wu.L0;
import android.content.res.Resources;
import android.net.Uri;
import com.kakao.talk.application.App;
import com.kakao.talk.bubble.multiphoto.MultiPhotoAttachment;
import com.kakao.talk.chat.media.ChatMediaUri;
import com.kakao.talk.db.model.chatlog.m;
import com.kakao.talk.drawer.model.DrawerKey;
import com.kakao.talk.drawer.warehouse.model.WarehouseKey;
import com.kakao.talk.drawer.warehouse.repository.api.data.ContentIdentifier;
import com.kakao.talk.util.ImageUtils;
import java.io.File;
import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import ry0.C2603J0;
import ry0.C2730t;
import ry0.C2804o0;
import ry0.EnumC3280a;
import zf.i0;

/* JADX INFO: compiled from: MultiPhotoChatLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0010\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0005J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u001b\u0010\u0017J\u000f\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\bJ\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u001d\u0010\u0019J\u0015\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u001e\u0010\u0019J\u0015\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u001f\u0010\u0019J\u0015\u0010!\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u0006¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020#2\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020#2\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b&\u0010%J\u0015\u0010'\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b)\u0010(J\u0015\u0010*\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b,\u0010\u0019J\u0015\u0010-\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b-\u0010+J\u000f\u0010.\u001a\u00020\tH\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\t2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\t¢\u0006\u0004\b4\u0010/J\u0015\u00105\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b5\u0010+J\u0015\u00106\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b6\u0010+J\u0015\u00107\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b7\u0010+J\u0015\u00108\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b8\u0010+J\u000f\u00109\u001a\u00020\tH\u0016¢\u0006\u0004\b9\u0010/J\u001d\u0010:\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u00109\u001a\u00020\t¢\u0006\u0004\b:\u0010;J\u001d\u0010<\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u00062\u0006\u00109\u001a\u00020\t¢\u0006\u0004\b<\u0010=J\u001d\u0010>\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u00109\u001a\u00020\t¢\u0006\u0004\b>\u0010;J\u001d\u0010?\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u00062\u0006\u00109\u001a\u00020\t¢\u0006\u0004\b?\u0010=J\u001d\u0010@\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u00109\u001a\u00020\t¢\u0006\u0004\b@\u0010;J\u001d\u0010A\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u00062\u0006\u00109\u001a\u00020\t¢\u0006\u0004\bA\u0010=J\u000f\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bC\u0010DJ\u000f\u0010F\u001a\u00020EH\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bI\u0010JJ\u000f\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020#H\u0016¢\u0006\u0004\bN\u0010OJ\u000f\u0010Q\u001a\u00020PH\u0016¢\u0006\u0004\bQ\u0010RJ\u0017\u0010U\u001a\u00020\t2\u0006\u0010T\u001a\u00020SH\u0016¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\u0006H\u0016¢\u0006\u0004\bW\u0010\bJ\u000f\u0010Y\u001a\u00020XH\u0016¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020\tH\u0016¢\u0006\u0004\b[\u0010/J\u000f\u0010]\u001a\u00020\\H\u0016¢\u0006\u0004\b]\u0010^R\"\u0010c\u001a\u00020\t8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b_\u0010W\u001a\u0004\b`\u0010/\"\u0004\ba\u0010bR(\u0010i\u001a\u0004\u0018\u00010d2\b\u0010e\u001a\u0004\u0018\u00010d8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b,\u0010f\u001a\u0004\bg\u0010hR*\u0010l\u001a\u00020\t2\u0006\u0010e\u001a\u00020\t8F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010W\u001a\u0004\bj\u0010/\"\u0004\bk\u0010bR\u0016\u0010n\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bm\u0010\bR\u0014\u0010p\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bo\u0010\bR\u0016\u0010s\u001a\u0004\u0018\u00010\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bq\u0010rR\u0016\u0010u\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bt\u0010\bR\u0014\u0010w\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bv\u0010\bR\u0014\u0010y\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bx\u0010OR\u0014\u0010}\u001a\u00020z8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b{\u0010|R\u0014\u0010\u007f\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b~\u0010/R\u0016\u0010\u0081\u0001\u001a\u00020#8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0080\u0001\u0010OR\u0016\u0010\u0083\u0001\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0082\u0001\u0010\bR\u0016\u0010\u0085\u0001\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0084\u0001\u0010/¨\u0006\u0086\u0001"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/m;", "Lcom/kakao/talk/db/model/chatlog/c;", "LAu/t;", "LXv/f;", "<init>", "()V", "", "B", "()Ljava/lang/String;", "", "narrative", "maskSpoiler", "G0", "(ZZ)Ljava/lang/String;", "", "C0", "x0", "", "G2", "()I", "position", "Ljava/io/File;", "I2", "(I)Ljava/io/File;", "J2", "(I)Ljava/lang/String;", "K2", "y2", "h", "z2", "E2", "L2", "token", "H2", "(Ljava/lang/String;)I", "", "A2", "(I)J", "B2", "M2", "(I)I", "D2", "T2", "(I)Z", "x2", "N2", "k", "()Z", "Lzf/i0;", "target", "F", "(Lzf/i0;)Z", "O2", "R2", "Q2", "S2", "P2", "isExpired", "W2", "(IZ)V", "X2", "(Ljava/lang/String;Z)V", "U2", "V2", "Y2", "Z2", "Lcom/kakao/talk/drawer/model/DrawerKey;", "x", "()Lcom/kakao/talk/drawer/model/DrawerKey;", "LPj/c0;", "T", "()LPj/c0;", "LWu/L0;", "W", "()LWu/L0;", "LAu/c;", "p0", "()LAu/c;", "m", "()J", "Lcom/kakao/talk/drawer/warehouse/model/WarehouseKey;", "j0", "()Lcom/kakao/talk/drawer/warehouse/model/WarehouseKey;", "LXv/d;", "other", "o0", "(LXv/d;)Z", "Z", "Lkw/b;", "b0", "()Lkw/b;", "l0", "Lcom/kakao/talk/drawer/warehouse/repository/api/data/ContentIdentifier;", "A", "()Lcom/kakao/talk/drawer/warehouse/repository/api/data/ContentIdentifier;", "i2", "i", "q0", "(Z)V", "bookmarked", "Lcom/kakao/talk/bubble/multiphoto/MultiPhotoAttachment;", "value", "Lcom/kakao/talk/bubble/multiphoto/MultiPhotoAttachment;", "F2", "()Lcom/kakao/talk/bubble/multiphoto/MultiPhotoAttachment;", "multiPhotoAttachment", "C2", "setGridMode", "gridMode", "u1", "thumbnailFileKey", "v1", "thumbnailUrl", "P0", "()Ljava/io/File;", "contentFile", "Q0", "contentFileKey", "j", "contentRelayToken", "T0", "contentSize", "Landroid/net/Uri;", "l", "()Landroid/net/Uri;", "thumbnailUri", "V", "hasThumbnail", "u", "chatId", "q", "kageToken", "S", "hasHighQuality", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class m extends c implements Au.t, Xv.f {

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
    public boolean bookmarked;

    /* JADX INFO: renamed from: x2, reason: from kotlin metadata */
    public MultiPhotoAttachment multiPhotoAttachment;

    /* JADX INFO: renamed from: y2, reason: from kotlin metadata */
    public boolean gridMode = true;

    public static final Unit w2(Ry0.e eVar) {
        Intrinsics.j(eVar, "$this$Json");
        eVar.j(true);
        return Unit.a;
    }

    @Override // Xv.d
    public ContentIdentifier A() {
        return new ContentIdentifier(getId(), (String) null, (String) null, kw.k.MEDIA, false, (List) null, 54, (DefaultConstructorMarker) null);
    }

    public final long A2(int position) {
        List<Long> listG;
        MultiPhotoAttachment multiPhotoAttachment = this.multiPhotoAttachment;
        if (multiPhotoAttachment == null || (listG = multiPhotoAttachment.g()) == null) {
            return 0L;
        }
        return ((position < 0 || position >= listG.size()) ? 0L : listG.get(position)).longValue();
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String B() {
        try {
            String string = App.I.a().getString(2132021162, Integer.valueOf(G2()));
            Intrinsics.g(string);
            return string;
        } catch (Resources.NotFoundException unused) {
            return super.B();
        }
    }

    public final long B2(int position) {
        List<Long> listG;
        long jLongValue = 0;
        for (int i = 0; i < position; i++) {
            MultiPhotoAttachment multiPhotoAttachment = this.multiPhotoAttachment;
            jLongValue += (multiPhotoAttachment == null || (listG = multiPhotoAttachment.g()) == null) ? 0L : listG.get(i).longValue();
        }
        return jLongValue;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public void C0() {
        if (this.multiPhotoAttachment == null) {
            return;
        }
        try {
            int iG2 = G2();
            for (int i = 0; i < iG2; i++) {
                File fileI2 = I2(i);
                if (fileI2 != null && fileI2.exists()) {
                    fileI2.delete();
                }
                File fileY2 = y2(i);
                if (fileY2 != null && fileY2.exists()) {
                    fileY2.delete();
                }
            }
        } catch (Exception unused) {
        }
    }

    public final boolean C2() {
        return true;
    }

    public final int D2(int position) {
        List<Integer> listD;
        MultiPhotoAttachment multiPhotoAttachment = this.multiPhotoAttachment;
        if (multiPhotoAttachment == null || (listD = multiPhotoAttachment.d()) == null) {
            return 0;
        }
        return ((position < 0 || position >= listD.size()) ? 0 : listD.get(position)).intValue();
    }

    public final String E2(int position) {
        List<String> listE;
        MultiPhotoAttachment multiPhotoAttachment = this.multiPhotoAttachment;
        if (multiPhotoAttachment != null && (listE = multiPhotoAttachment.e()) != null) {
            String str = (position < 0 || position >= listE.size()) ? "" : listE.get(position);
            if (str != null) {
                return str;
            }
        }
        return "";
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public boolean F(i0 target) {
        Intrinsics.j(target, "target");
        return false;
    }

    /* JADX INFO: renamed from: F2, reason: from getter */
    public final MultiPhotoAttachment getMultiPhotoAttachment() {
        return this.multiPhotoAttachment;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String G0(boolean narrative, boolean maskSpoiler) {
        try {
            String string = narrative ? App.I.a().getString(2132021163, Integer.valueOf(G2())) : App.I.a().getString(2132021162, Integer.valueOf(G2()));
            Intrinsics.g(string);
            return string;
        } catch (Resources.NotFoundException unused) {
            return super.G0(narrative, maskSpoiler);
        }
    }

    public final int G2() {
        List<Integer> listL;
        MultiPhotoAttachment multiPhotoAttachment = this.multiPhotoAttachment;
        if (multiPhotoAttachment == null || (listL = multiPhotoAttachment.l()) == null) {
            return 0;
        }
        return listL.size();
    }

    public final int H2(String token) {
        List<String> listK;
        Intrinsics.j(token, "token");
        MultiPhotoAttachment multiPhotoAttachment = this.multiPhotoAttachment;
        if (multiPhotoAttachment == null || (listK = multiPhotoAttachment.k()) == null) {
            return -1;
        }
        return listK.indexOf(token);
    }

    public final File I2(int position) {
        String strJ2 = J2(position);
        if (strJ2 == null || StringsKt__StringsKt.z0(strJ2)) {
            return null;
        }
        return com.kakao.talk.util.n.t(strJ2, String.valueOf(u()), Op.c.Photo.getValue());
    }

    public final String J2(int position) {
        return H.c(this, position, true);
    }

    public final String K2(int position) {
        List<String> listI;
        MultiPhotoAttachment multiPhotoAttachment = this.multiPhotoAttachment;
        if (multiPhotoAttachment != null && (listI = multiPhotoAttachment.i()) != null) {
            String str = (position < 0 || position >= listI.size()) ? "" : listI.get(position);
            if (str != null) {
                return str;
            }
        }
        return "";
    }

    public final String L2(int position) {
        List<String> listK;
        MultiPhotoAttachment multiPhotoAttachment = this.multiPhotoAttachment;
        if (multiPhotoAttachment != null && (listK = multiPhotoAttachment.k()) != null) {
            String str = (position < 0 || position >= listK.size()) ? "" : listK.get(position);
            if (str != null) {
                return str;
            }
        }
        return "";
    }

    public final int M2(int position) {
        List<Integer> listL;
        MultiPhotoAttachment multiPhotoAttachment = this.multiPhotoAttachment;
        if (multiPhotoAttachment == null || (listL = multiPhotoAttachment.l()) == null) {
            return 0;
        }
        return ((position < 0 || position >= listL.size()) ? 0 : listL.get(position)).intValue();
    }

    public final boolean N2(int position) {
        String str;
        List<String> listC;
        if (v() != Op.c.MultiPhoto) {
            return false;
        }
        MultiPhotoAttachment multiPhotoAttachment = this.multiPhotoAttachment;
        if (multiPhotoAttachment == null || (listC = multiPhotoAttachment.c()) == null || (str = (String) CollectionsKt.getOrNull(listC, position)) == null) {
            str = "";
        }
        return !StringsKt__StringsKt.z0(str);
    }

    public final boolean O2() {
        int iG2 = G2();
        for (int i = 0; i < iG2; i++) {
            if (P2(i)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public File P0() {
        return y2(0);
    }

    public final boolean P2(int position) {
        C2730t c2730tD0 = C2603J0.INSTANCE.j().d0(getChatRoomId());
        return (c2730tD0 == null || !c2730tD0.H2()) ? em.t.a().i().getDrawerUserInfo().b() ? R2(position) && Q2(position) && a1.a(y2(position)) == null : (Z0.a.I0(this) || R2(position)) && a1.a(y2(position)) == null : App.I.a().j().i().getDrawerUserInfo().b() ? R2(position) && Q2(position) && S2(position) && a1.a(y2(position)) == null : (Z0.a.I0(this) || R2(position)) && S2(position) && a1.a(y2(position)) == null;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String Q0() {
        return z2(0);
    }

    public final boolean Q2(int position) throws JSONException {
        if (!this.v.B("isDrawerKageExpired")) {
            return false;
        }
        Object obj = this.v.k().get("isDrawerKageExpired");
        Intrinsics.h(obj, "null cannot be cast to non-null type kotlin.String");
        b.a aVar = Ry0.b.d;
        aVar.a();
        return ArraysKt___ArraysKt.l0((Object[]) aVar.c(new R0(Reflection.c(Integer.class), X.a), (String) obj), Integer.valueOf(position));
    }

    public final boolean R2(int position) throws JSONException {
        if (!this.v.B("isKageExpired")) {
            return false;
        }
        Object obj = this.v.k().get("isKageExpired");
        Intrinsics.h(obj, "null cannot be cast to non-null type kotlin.String");
        b.a aVar = Ry0.b.d;
        aVar.a();
        return ArraysKt___ArraysKt.l0((Object[]) aVar.c(new R0(Reflection.c(Integer.class), X.a), (String) obj), Integer.valueOf(position));
    }

    public boolean S() {
        JSONObject jSONObjectZ1 = z1();
        if (jSONObjectZ1 != null) {
            return jSONObjectZ1.has("urlh") || jSONObjectZ1.has("tkh");
        }
        return false;
    }

    public final boolean S2(int position) throws JSONException {
        C2730t c2730tD0 = C2603J0.INSTANCE.j().d0(getChatRoomId());
        if (c2730tD0 != null && !c2730tD0.B1()) {
            return true;
        }
        if (!this.v.B("isWarehouseKageExpired")) {
            return false;
        }
        Object obj = this.v.k().get("isWarehouseKageExpired");
        Intrinsics.h(obj, "null cannot be cast to non-null type kotlin.String");
        b.a aVar = Ry0.b.d;
        aVar.a();
        return ArraysKt___ArraysKt.l0((Object[]) aVar.c(new R0(Reflection.c(Integer.class), X.a), (String) obj), Integer.valueOf(position));
    }

    public c0 T() {
        return c0.MULTI_PHOTO;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public long T0() {
        List<Long> listG;
        MultiPhotoAttachment multiPhotoAttachment = this.multiPhotoAttachment;
        if (multiPhotoAttachment == null || (listG = multiPhotoAttachment.g()) == null) {
            return 0L;
        }
        return CollectionsKt.sumOfLong(listG);
    }

    public final boolean T2(int position) {
        File fileY2;
        List<String> listF;
        if (v() != Op.c.MultiPhoto) {
            return false;
        }
        MultiPhotoAttachment multiPhotoAttachment = this.multiPhotoAttachment;
        String str = "";
        if (multiPhotoAttachment != null && (listF = multiPhotoAttachment.f()) != null) {
            String str2 = (position < 0 || position >= listF.size()) ? "" : listF.get(position);
            if (str2 != null) {
                str = str2;
            }
        }
        if (iy0.s.J("image/gif", str, true)) {
            return true;
        }
        String strD = Mz0.l.d(L2(position));
        EnumC3280a enumC3280a = EnumC3280a.GIF;
        if (iy0.s.J(strD, enumC3280a.getExtension(), true)) {
            return true;
        }
        try {
            fileY2 = y2(position);
        } catch (IOException unused) {
        }
        return (fileY2 != null ? ImageUtils.n0(fileY2.getPath()) : null) == enumC3280a;
    }

    public final void U2(int position, boolean isExpired) throws JSONException {
        if (!this.v.B("isDrawerKageExpired")) {
            HashSet hashSet = new HashSet();
            if (isExpired) {
                hashSet.add(Integer.valueOf(position));
                JSONObject jSONObjectK = this.v.k();
                b.a aVar = Ry0.b.d;
                aVar.a();
                jSONObjectK.put("isDrawerKageExpired", aVar.b(new S(X.a), hashSet));
                C2804o0 c2804o0 = this.v;
                c2804o0.B0(c2804o0.toString());
                j2(true);
                return;
            }
            return;
        }
        Object obj = this.v.k().get("isDrawerKageExpired");
        Intrinsics.h(obj, "null cannot be cast to non-null type kotlin.String");
        b.a aVar2 = Ry0.b.d;
        aVar2.a();
        X x = X.a;
        Set set = (Set) aVar2.c(new e0(x), (String) obj);
        if (isExpired) {
            if (set.contains(Integer.valueOf(position))) {
                return;
            }
            set.add(Integer.valueOf(position));
            JSONObject jSONObjectK2 = this.v.k();
            aVar2.a();
            jSONObjectK2.put("isDrawerKageExpired", aVar2.b(new e0(x), set));
            C2804o0 c2804o02 = this.v;
            c2804o02.B0(c2804o02.toString());
            j2(true);
            return;
        }
        if (set.contains(Integer.valueOf(position))) {
            set.remove(Integer.valueOf(position));
            JSONObject jSONObjectK3 = this.v.k();
            aVar2.a();
            jSONObjectK3.put("isDrawerKageExpired", aVar2.b(new e0(x), set));
            C2804o0 c2804o03 = this.v;
            c2804o03.B0(c2804o03.toString());
            j2(true);
        }
    }

    public boolean V() {
        return a1.a(I2(0)) != null;
    }

    public final void V2(String token, boolean isExpired) throws JSONException {
        Intrinsics.j(token, "token");
        int iH2 = H2(token);
        if (iH2 >= 0) {
            U2(iH2, isExpired);
        }
    }

    @Override // Au.n
    public L0 W() {
        return L0.MULTI_PHOTO_VIEW;
    }

    public final void W2(int position, boolean isExpired) throws JSONException {
        if (!this.v.B("isKageExpired")) {
            HashSet hashSet = new HashSet();
            if (isExpired) {
                hashSet.add(Integer.valueOf(position));
            }
            JSONObject jSONObjectK = this.v.k();
            b.a aVar = Ry0.b.d;
            aVar.a();
            jSONObjectK.put("isKageExpired", aVar.b(new S(X.a), hashSet));
            C2804o0 c2804o0 = this.v;
            c2804o0.B0(c2804o0.toString());
            j2(true);
            return;
        }
        Object obj = this.v.k().get("isKageExpired");
        Intrinsics.h(obj, "null cannot be cast to non-null type kotlin.String");
        b.a aVar2 = Ry0.b.d;
        aVar2.a();
        X x = X.a;
        Set set = (Set) aVar2.c(new e0(x), (String) obj);
        if (set.contains(Integer.valueOf(position))) {
            return;
        }
        if (isExpired) {
            set.add(Integer.valueOf(position));
        }
        JSONObject jSONObjectK2 = this.v.k();
        aVar2.a();
        jSONObjectK2.put("isKageExpired", aVar2.b(new e0(x), set));
        C2804o0 c2804o02 = this.v;
        c2804o02.B0(c2804o02.toString());
        j2(true);
    }

    public final void X2(String token, boolean isExpired) throws JSONException {
        Intrinsics.j(token, "token");
        int iH2 = H2(token);
        if (iH2 >= 0) {
            W2(iH2, isExpired);
        }
    }

    public final void Y2(int position, boolean isExpired) throws JSONException {
        if (!this.v.B("isWarehouseKageExpired")) {
            HashSet hashSet = new HashSet();
            if (isExpired) {
                hashSet.add(Integer.valueOf(position));
                JSONObject jSONObjectK = this.v.k();
                b.a aVar = Ry0.b.d;
                aVar.a();
                jSONObjectK.put("isWarehouseKageExpired", aVar.b(new S(X.a), hashSet));
                C2804o0 c2804o0 = this.v;
                c2804o0.B0(c2804o0.toString());
                j2(true);
                return;
            }
            return;
        }
        Object obj = this.v.k().get("isWarehouseKageExpired");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            return;
        }
        b.a aVar2 = Ry0.b.d;
        aVar2.a();
        X x = X.a;
        Set set = (Set) aVar2.c(new e0(x), str);
        if (isExpired) {
            if (set.contains(Integer.valueOf(position))) {
                return;
            }
            set.add(Integer.valueOf(position));
            JSONObject jSONObjectK2 = this.v.k();
            aVar2.a();
            jSONObjectK2.put("isWarehouseKageExpired", aVar2.b(new e0(x), set));
            C2804o0 c2804o02 = this.v;
            c2804o02.B0(c2804o02.toString());
            j2(true);
            return;
        }
        if (set.contains(Integer.valueOf(position))) {
            set.remove(Integer.valueOf(position));
            JSONObject jSONObjectK3 = this.v.k();
            aVar2.a();
            jSONObjectK3.put("isWarehouseKageExpired", aVar2.b(new e0(x), set));
            C2804o0 c2804o03 = this.v;
            c2804o03.B0(c2804o03.toString());
            j2(true);
        }
    }

    @Override // Xv.d
    /* JADX INFO: renamed from: Z */
    public String getId() {
        return String.valueOf(getId());
    }

    public final void Z2(String token, boolean isExpired) throws JSONException {
        Intrinsics.j(token, "token");
        int iH2 = H2(token);
        if (iH2 >= 0) {
            Y2(iH2, isExpired);
        }
    }

    @Override // Xv.d
    public kw.b b0() {
        return kw.b.IMAGE;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String h() {
        return E2(0);
    }

    @Override // Au.n
    /* JADX INFO: renamed from: i, reason: from getter */
    public boolean getBookmarked() {
        return this.bookmarked;
    }

    @Override // Au.s
    public boolean isExpired() {
        return P2(0);
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String j() {
        return L2(0);
    }

    @Override // Xv.d
    public WarehouseKey j0() {
        return new WarehouseKey(String.valueOf(getId()), getId());
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    @Override // com.kakao.talk.db.model.chatlog.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean k() {
        /*
            r4 = this;
            com.kakao.talk.bubble.multiphoto.MultiPhotoAttachment r4 = r4.multiPhotoAttachment
            r0 = 1
            r1 = 0
            if (r4 == 0) goto L43
            java.util.List r4 = r4.c()
            if (r4 == 0) goto L43
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            boolean r2 = r4 instanceof java.util.Collection
            if (r2 == 0) goto L1c
            r2 = r4
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L1c
            goto L43
        L1c:
            java.util.Iterator r4 = r4.iterator()
            r2 = r1
        L21:
            boolean r3 = r4.hasNext()
            if (r3 == 0) goto L44
            java.lang.Object r3 = r4.next()
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto L38
            boolean r3 = kotlin.text.StringsKt__StringsKt.z0(r3)
            if (r3 == 0) goto L36
            goto L38
        L36:
            r3 = r1
            goto L39
        L38:
            r3 = r0
        L39:
            if (r3 != 0) goto L21
            int r2 = r2 + 1
            if (r2 >= 0) goto L21
            kotlin.collections.CollectionsKt.throwCountOverflow()
            goto L21
        L43:
            r2 = r1
        L44:
            if (r2 == 0) goto L47
            return r0
        L47:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.m.k():boolean");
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
        if (!(other instanceof m)) {
            return false;
        }
        m mVar = (m) other;
        return Intrinsics.e(mVar.j0(), j0()) && Intrinsics.e(mVar.A(), A()) && mVar.getBookmarked() == getBookmarked();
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
        return J2(0);
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String v1() {
        return K2(0);
    }

    @Override // Au.n
    public DrawerKey x() {
        return new DrawerKey(String.valueOf(getId()), getId(), getId());
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public void x0() {
        String attachment = getAttachment();
        if (attachment != null) {
            Ry0.b bVarB = Ry0.w.b((Ry0.b) null, new Function1() { // from class: hs.j0
                public final Object invoke(Object obj) {
                    return m.w2((e) obj);
                }
            }, 1, (Object) null);
            bVarB.a();
            this.multiPhotoAttachment = (MultiPhotoAttachment) bVarB.c(Ny0.a.u(MultiPhotoAttachment.INSTANCE.serializer()), attachment);
        }
    }

    public final String x2(int position) {
        List<String> listC;
        String str;
        MultiPhotoAttachment multiPhotoAttachment = this.multiPhotoAttachment;
        return (multiPhotoAttachment == null || (listC = multiPhotoAttachment.c()) == null || (str = (String) CollectionsKt.getOrNull(listC, position)) == null) ? "" : str;
    }

    public final File y2(int position) {
        String strZ2 = z2(position);
        if (strZ2 == null || StringsKt__StringsKt.z0(strZ2)) {
            return null;
        }
        return com.kakao.talk.util.n.t(strZ2, String.valueOf(u()), Op.c.Photo.getValue());
    }

    public final String z2(int position) {
        return H.c(this, position, false);
    }
}
