package com.kakao.talk.db.model.chatlog;

import L00.H;
import L00.z0;
import Pj.c0;
import Wu.L0;
import Xq.y2;
import android.content.res.Resources;
import android.net.Uri;
import com.kakao.talk.application.App;
import com.kakao.talk.drawer.model.DrawerKey;
import com.kakao.talk.drawer.model.b;
import com.kakao.talk.drawer.warehouse.model.WarehouseKey;
import com.kakao.talk.drawer.warehouse.repository.api.data.ContentIdentifier;
import java.io.File;
import java.util.List;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;
import ry0.C1298d;
import ry0.C2603J0;
import ry0.C2730t;
import ry0.M;

/* JADX INFO: renamed from: com.kakao.talk.db.model.chatlog.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AudioChatLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\bJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\tH\u0016¢\u0006\u0004\b\"\u0010#J\u0011\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0014H\u0016¢\u0006\u0004\b*\u0010\u0016J\u000f\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\tH\u0016¢\u0006\u0004\b.\u0010#R\"\u00103\u001a\u00020\t8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b/\u0010\u001e\u001a\u0004\b0\u0010#\"\u0004\b1\u00102R\u0016\u00105\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\bR\u0014\u00107\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u0010\bR\u0014\u00109\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u0010\u0016R\u0014\u0010;\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010\u0016R\u0016\u0010?\u001a\u0004\u0018\u00010<8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0016\u0010A\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b@\u0010\bR\u0014\u0010C\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010\u0016R\u0014\u0010E\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010\bR\u0014\u0010I\u001a\u00020F8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0014\u0010K\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010#R\u0014\u0010M\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010#¨\u0006N"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/b;", "Lcom/kakao/talk/db/model/chatlog/c;", "Lcom/kakao/talk/drawer/model/b;", "LXv/c;", "<init>", "()V", "", "B", "()Ljava/lang/String;", "", "narrative", "maskSpoiler", "G0", "(ZZ)Ljava/lang/String;", "LWu/L0;", "W", "()LWu/L0;", "LAu/c;", "p0", "()LAu/c;", "", "m", "()J", "Lcom/kakao/talk/drawer/warehouse/model/WarehouseKey;", "j0", "()Lcom/kakao/talk/drawer/warehouse/model/WarehouseKey;", "LXv/d;", "other", "o0", "(LXv/d;)Z", "Z", "Lkw/b;", "b0", "()Lkw/b;", "l0", "()Z", "Lcom/kakao/talk/drawer/warehouse/repository/api/data/ContentIdentifier;", "A", "()Lcom/kakao/talk/drawer/warehouse/repository/api/data/ContentIdentifier;", "Lcom/kakao/talk/drawer/model/DrawerKey;", "x", "()Lcom/kakao/talk/drawer/model/DrawerKey;", "a0", "LPj/c0;", "T", "()LPj/c0;", "isExpired", "i2", "i", "q0", "(Z)V", "bookmarked", "Q0", "contentFileKey", "getName", "name", "getSize", "size", "D", "expiredTime", "Ljava/io/File;", "d0", "()Ljava/io/File;", "localFileIfExists", "f0", "fileUri", "u", "chatId", "q", "kageToken", "Landroid/net/Uri;", "l", "()Landroid/net/Uri;", "thumbnailUri", "V", "hasThumbnail", "S", "hasHighQuality", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1900b extends c implements com.kakao.talk.drawer.model.b, Xv.c {

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
    public boolean bookmarked;

    /* JADX INFO: renamed from: com.kakao.talk.db.model.chatlog.b$a */
    /* JADX INFO: compiled from: AudioChatLog.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)I"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.AudioChatLog$isExpired$expiredTime$1", f = "AudioChatLog.kt", l = {158}, m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function2<M, Continuation<? super Integer>, Object> {
        public int C;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                return obj;
            }
            ResultKt.b(obj);
            uy0.g gVarInvoke = y2.C.I().a().invoke();
            this.C = 1;
            Object objG = uy0.i.G(gVarInvoke, this);
            return objG == objF ? objF : objG;
        }

        public final Object invoke(M m, Continuation<? super Integer> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    @Override // Xv.d
    public ContentIdentifier A() {
        return new ContentIdentifier(getId(), j(), "", kw.k.FILE, false, (List) null, 48, (DefaultConstructorMarker) null);
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    /* JADX INFO: renamed from: B */
    public String getDisplayMessage() {
        try {
            String string = App.I.a().getString(2132021157);
            Intrinsics.g(string);
            return string;
        } catch (Resources.NotFoundException unused) {
            return super.getDisplayMessage();
        }
    }

    @Override // com.kakao.talk.drawer.model.b
    /* JADX INFO: renamed from: D */
    public long getExpiredTime() {
        JSONObject jSONObject = get_attachmentJson();
        return jSONObject != null ? jSONObject.optLong("expire") : ((long) (getCreatedAt() + C1298d.b.B().getTrailerInfo().getContentExpireTime())) * 1000;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String G0(boolean narrative, boolean maskSpoiler) {
        try {
            String string = App.I.a().getString(narrative ? 2132021158 : 2132021157);
            Intrinsics.g(string);
            return string;
        } catch (Resources.NotFoundException unused) {
            return super.G0(narrative, maskSpoiler);
        }
    }

    @Override // com.kakao.talk.drawer.model.b
    public L0 M() {
        return b.a.a(this);
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String Q0() {
        return H.b(this, false);
    }

    public boolean S() {
        return false;
    }

    public c0 T() {
        return c0.FILE;
    }

    public boolean V() {
        return false;
    }

    @Override // Au.n
    public L0 W() {
        return L0.FILE_VIEW;
    }

    @Override // Xv.d
    /* JADX INFO: renamed from: Z */
    public String getId() {
        return String.valueOf(getId());
    }

    @Override // com.kakao.talk.drawer.model.b
    public long a0() {
        return getChatRoomId();
    }

    @Override // Xv.d
    public kw.b b0() {
        return kw.b.VOICE;
    }

    @Override // Xv.c
    public File d0() {
        return P0();
    }

    @Override // com.kakao.talk.drawer.model.b
    public String f0() {
        Uri uriFromFile;
        File fileP0 = P0();
        if (fileP0 == null || (uriFromFile = Uri.fromFile(fileP0)) == null) {
            return null;
        }
        return uriFromFile.toString();
    }

    @Override // com.kakao.talk.drawer.model.b
    public String getName() {
        String strD;
        String strJ = j();
        if (StringsKt__StringsKt.z0(strJ) || (strD = Mz0.l.d(strJ)) == null || StringsKt__StringsKt.z0(strD)) {
            return z0.j(((long) getCreatedAt()) * 1000, TimeZone.getTimeZone("Asia/Seoul"));
        }
        return z0.j(((long) getCreatedAt()) * 1000, TimeZone.getTimeZone("Asia/Seoul")) + "." + strD;
    }

    @Override // com.kakao.talk.drawer.model.b, Xv.c
    public long getSize() {
        JSONObject jSONObjectZ1 = z1();
        if (jSONObjectZ1 == null) {
            return 0L;
        }
        long jOptLong = jSONObjectZ1.optLong("s");
        return jOptLong <= 0 ? jSONObjectZ1.optLong("size_3gp") : jOptLong;
    }

    @Override // Au.n
    /* JADX INFO: renamed from: i, reason: from getter */
    public boolean getBookmarked() {
        return this.bookmarked;
    }

    @Override // Au.s
    public boolean isExpired() {
        long jD;
        C2730t c2730tD0 = C2603J0.INSTANCE.j().d0(getChatRoomId());
        boolean zB = App.I.a().j().i().getDrawerUserInfo().b();
        if (c2730tD0 == null || !c2730tD0.q2()) {
            jD = getExpiredTime();
        } else {
            JSONObject jSONObject = get_attachmentJson();
            jD = jSONObject != null ? jSONObject.optLong("expire") : ((long) (getCreatedAt() + ((Number) ry0.i.f((CoroutineContext) null, new a(null), 1, (Object) null)).intValue())) * 1000;
        }
        if (jD < System.currentTimeMillis()) {
            return ((c2730tD0 != null && c2730tD0.H2() && c2730tD0.B1()) || zB) ? false : true;
        }
        return false;
    }

    @Override // Xv.d
    public WarehouseKey j0() {
        return new WarehouseKey(String.valueOf(getId()), getId());
    }

    public Uri l() {
        Uri uri = Uri.EMPTY;
        Intrinsics.i(uri, "EMPTY");
        return uri;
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
        if (!(other instanceof C1900b)) {
            return false;
        }
        C1900b c1900b = (C1900b) other;
        return c1900b.j0() == j0() && c1900b.A() == A() && c1900b.getBookmarked() == getBookmarked();
    }

    @Override // Au.n
    public Au.c p0() {
        return Au.c.VOICE;
    }

    public String q() {
        JSONObject jSONObjectZ1 = z1();
        String strOptString = jSONObjectZ1 != null ? jSONObjectZ1.optString("k", "") : null;
        return strOptString == null ? "" : strOptString;
    }

    @Override // Au.n
    public void q0(boolean z) {
        this.bookmarked = z;
    }

    public long u() {
        return getChatRoomId();
    }

    @Override // Au.n
    public DrawerKey x() {
        return new DrawerKey(String.valueOf(getId()), getId(), getId());
    }
}
