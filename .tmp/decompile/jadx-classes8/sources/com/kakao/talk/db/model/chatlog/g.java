package com.kakao.talk.db.model.chatlog;

import IZ.a0;
import L00.H;
import L00.r0;
import Pj.c0;
import Wu.L0;
import XK.g;
import android.graphics.Bitmap;
import android.net.Uri;
import com.kakao.talk.application.App;
import com.kakao.talk.db.model.chatlog.g;
import com.kakao.talk.drawer.model.DrawerKey;
import com.kakao.talk.drawer.model.b;
import com.kakao.talk.drawer.warehouse.model.WarehouseKey;
import com.kakao.talk.drawer.warehouse.repository.api.data.ContentIdentifier;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import ry0.C1064B;
import ry0.C1927c;
import ry0.C2603J0;
import ry0.C2730t;
import ry0.M;
import ry0.N;
import ry0.O;
import ry0.d0;

/* JADX INFO: compiled from: FileChatLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001xB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\u0005J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u001aH\u0016¢\u0006\u0004\b#\u0010\u001cJ\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u000bH\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\bH\u0016¢\u0006\u0004\b0\u0010\u0016J\u0011\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00105\u001a\u000204H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0006H\u0016¢\u0006\u0004\b7\u0010\u0005R\"\u0010<\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b8\u0010+\u001a\u0004\b9\u0010\u0016\"\u0004\b:\u0010;R$\u0010C\u001a\u00020=2\u0006\u0010>\u001a\u00020=8\u0006@BX\u0086.¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\"\u0010F\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010+\u001a\u0004\bD\u0010\u0016\"\u0004\bE\u0010;R#\u0010L\u001a\n H*\u0004\u0018\u00010G0G8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bI\u0010KR\u0011\u0010N\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\bM\u0010\u0016R\u0011\u0010P\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\bO\u0010\u0016R\u0011\u0010R\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\bQ\u0010\u0016R\u0011\u0010T\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\bS\u0010\u0016R\u0016\u0010X\u001a\u0004\u0018\u00010U8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bV\u0010WR\u0013\u0010Z\u001a\u0004\u0018\u00010U8G¢\u0006\u0006\u001a\u0004\bY\u0010WR\u0011\u0010\\\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b[\u0010\u0016R\u0011\u0010^\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b]\u0010\u0016R\u0013\u0010a\u001a\u0004\u0018\u00010_8F¢\u0006\u0006\u001a\u0004\b?\u0010`R\u0014\u0010c\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bb\u0010,R\u0014\u0010e\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bd\u0010\u001cR\u0014\u0010g\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bf\u0010\u001cR\u0014\u0010i\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bh\u0010,R\u0014\u0010k\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bj\u0010\u001cR\u0014\u0010m\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bl\u0010,R\u0014\u0010o\u001a\u00020G8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bn\u0010KR\u0014\u0010q\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bp\u0010\u0016R\u0014\u0010s\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\br\u0010\u0016R\u0016\u0010u\u001a\u0004\u0018\u00010\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bt\u0010,R\u0016\u0010w\u001a\u0004\u0018\u00010\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bv\u0010,¨\u0006y"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/g;", "Lcom/kakao/talk/db/model/chatlog/c;", "Lcom/kakao/talk/drawer/model/b;", "LXv/c;", "<init>", "()V", "", "x0", "", "narrative", "maskSpoiler", "", "G0", "(ZZ)Ljava/lang/String;", "Ldr/c;", "item", "", "metaDataMap", "K2", "(Ldr/c;Ljava/util/Map;)V", "A0", "isExpired", "()Z", "Lcom/kakao/talk/drawer/model/DrawerKey;", "x", "()Lcom/kakao/talk/drawer/model/DrawerKey;", "", "a0", "()J", "LWu/L0;", "W", "()LWu/L0;", "LAu/c;", "p0", "()LAu/c;", "m", "Lcom/kakao/talk/drawer/warehouse/model/WarehouseKey;", "j0", "()Lcom/kakao/talk/drawer/warehouse/model/WarehouseKey;", "LXv/d;", "other", "o0", "(LXv/d;)Z", "Z", "()Ljava/lang/String;", "Lkw/b;", "b0", "()Lkw/b;", "l0", "Lcom/kakao/talk/drawer/warehouse/repository/api/data/ContentIdentifier;", "A", "()Lcom/kakao/talk/drawer/warehouse/repository/api/data/ContentIdentifier;", "LPj/c0;", "T", "()LPj/c0;", "C0", "i2", "i", "q0", "(Z)V", "bookmarked", "Lcom/kakao/talk/db/model/chatlog/g$a;", "value", "x2", "Lcom/kakao/talk/db/model/chatlog/g$a;", "y2", "()Lcom/kakao/talk/db/model/chatlog/g$a;", "fileAttachment", "H2", "J2", "isForwardable", "Landroid/net/Uri;", "kotlin.jvm.PlatformType", "A2", "Lkotlin/Lazy;", "()Landroid/net/Uri;", "mediaViewThumbnail", "E2", "isFileExistsOnFileUriWithSizeCheck", "F2", "isFileExistsOnLocalFileWithSizeCheck", "D2", "isFileExistsOnDbWithSizeCheck", "G2", "isFileExistsOnUri", "Ljava/io/File;", "d0", "()Ljava/io/File;", "localFileIfExists", "z2", "localFileIfExistsOld", "C2", "isDownloadingSameContentRelayToken", "B2", "isDownloading", "LXK/g;", "()LXK/g;", "downloadRequest", "getName", "name", "getSize", "size", "D", "expiredTime", "f0", "fileUri", "u", "chatId", "q", "kageToken", "l", "thumbnailUri", "V", "hasThumbnail", "S", "hasHighQuality", "Q0", "contentFileKey", "u1", "thumbnailFileKey", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class g extends com.kakao.talk.db.model.chatlog.c implements com.kakao.talk.drawer.model.b, Xv.c {

    /* JADX INFO: renamed from: A2, reason: from kotlin metadata */
    public final Lazy mediaViewThumbnail = LazyKt__LazyJVMKt.b(new Function0() { // from class: hs.d0
        public final Object invoke() {
            return g.I2(this.C);
        }
    });

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
    public boolean bookmarked;

    /* JADX INFO: renamed from: x2, reason: from kotlin metadata */
    public a fileAttachment;

    /* JADX INFO: renamed from: y2, reason: from kotlin metadata */
    public boolean isForwardable;

    /* JADX INFO: compiled from: FileChatLog.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\rB\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B)\b\u0012\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\fR\u0017\u0010\u0011\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\r\u0010\u0015R\u0011\u0010\u001a\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001b\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/g$a;", "", "Lorg/json/JSONObject;", "attachment", "<init>", "(Lorg/json/JSONObject;)V", "", "name", "url", "", "size", "expire", "(Ljava/lang/String;Ljava/lang/String;JJ)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "fileName", "getUrl", "c", "J", "()J", "d", "", "e", "()Z", "isValidExpDate", "isExpired", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String fileName;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String url;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final long size;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final long expire;

        /* JADX INFO: renamed from: com.kakao.talk.db.model.chatlog.g$a$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: FileChatLog.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/g$a$a;", "", "<init>", "()V", "", "name", "url", "", "size", "expire", "Lcom/kakao/talk/db/model/chatlog/g$a;", "a", "(Ljava/lang/String;Ljava/lang/String;JJ)Lcom/kakao/talk/db/model/chatlog/g$a;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            public final a a(String name, String url, long size, long expire) {
                Intrinsics.j(name, "name");
                Intrinsics.j(url, "url");
                return new a(name, url, size, expire, null);
            }

            public Companion() {
            }
        }

        public /* synthetic */ a(String str, String str2, long j, long j2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, j, j2);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getExpire() {
            return this.expire;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getFileName() {
            return this.fileName;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final long getSize() {
            return this.size;
        }

        public final boolean d() {
            return !e() || this.expire < System.currentTimeMillis();
        }

        public final boolean e() {
            if (this.expire > 1447376136000L) {
                return true;
            }
            new Date(this.expire).toString();
            return false;
        }

        public a(JSONObject jSONObject) {
            String strOptString = jSONObject != null ? jSONObject.optString("name") : null;
            this.fileName = strOptString == null ? "" : strOptString;
            String strOptString2 = jSONObject != null ? jSONObject.optString("url") : null;
            this.url = strOptString2 != null ? strOptString2 : "";
            this.size = jSONObject != null ? jSONObject.optLong("size") : 0L;
            this.expire = jSONObject != null ? jSONObject.optLong("expire") : 0L;
        }

        public a(String str, String str2, long j, long j2) {
            this.fileName = str;
            this.url = str2;
            this.size = j;
            this.expire = j2;
        }
    }

    /* JADX INFO: compiled from: FileChatLog.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.FileChatLog$cleanUpFiles$1", f = "FileChatLog.kt", l = {387}, m = "invokeSuspend")
    public static final class b extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return g.this.new b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                ch.r rVar = ch.r.a;
                long id = g.this.getId();
                this.C = 1;
                if (rVar.i(id, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: FileChatLog.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/kakao/talk/db/model/chatlog/g$c", "LIZ/a0$b;", "", "b", "()Ljava/lang/Boolean;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends a0.b<Boolean> {
        public c() {
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Boolean call() {
            return Boolean.valueOf(g.this.G2());
        }
    }

    public static final Uri I2(g gVar) {
        try {
            File fileH = C1064B.a.H();
            int iHashCode = Long.hashCode(gVar.getId());
            File fileT1 = gVar.t1();
            if (fileT1 == null) {
                fileT1 = new File(fileH, "media_view_thumb_" + iHashCode + ".png");
            }
            if (fileT1.exists() && 0 < fileT1.length()) {
                return Uri.fromFile(fileT1);
            }
            Bitmap bitmapC = ch.b.a.c(Uri.parse(gVar.f0()), gVar.y2().getFileName(), 800);
            if (bitmapC == null) {
                return Uri.EMPTY;
            }
            FileOutputStream fileOutputStream = new FileOutputStream(fileT1);
            try {
                bitmapC.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
                CloseableKt.a(fileOutputStream, (Throwable) null);
                return Uri.fromFile(fileT1);
            } finally {
            }
        } catch (Exception unused) {
            return Uri.EMPTY;
        }
    }

    public static final void L2(Map map, C1927c c1927c, Boolean bool) {
        map.put("type", "f");
        if (Intrinsics.e(bool, Boolean.TRUE)) {
            map.put("f", "y");
        } else {
            map.put("f", "n");
        }
        c1927c.f(map).h();
    }

    @Override // Xv.d
    public ContentIdentifier A() {
        return new ContentIdentifier(getId(), j(), "", kw.k.FILE, false, (List) null, 48, (DefaultConstructorMarker) null);
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public void A0() {
        String strJ = j();
        String strValueOf = String.valueOf(getChatRoomId());
        if (strJ == null || strJ.length() == 0) {
            return;
        }
        XK.g gVarX2 = x2();
        if (gVarX2 != null) {
            Future futureK = gVarX2.k();
            if (!futureK.isDone()) {
                futureK.cancel(true);
            }
        }
        XK.n.a.i(strJ, strValueOf);
    }

    public final Uri A2() {
        return (Uri) this.mediaViewThumbnail.getValue();
    }

    public final boolean B2() {
        g.a aVarF;
        String strJ = j();
        return (strJ == null || strJ.length() == 0 || (aVarF = XK.n.a.F(strJ, getId())) == null || aVarF.a() == y2().getSize()) ? false : true;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public void C0() {
        super.C0();
        ch.c.a.g(this);
        ry0.i.d(N.a(d0.b().plus(Y40.b.a())), (CoroutineContext) null, (O) null, new b(null), 3, (Object) null);
    }

    public final boolean C2() {
        String strJ = j();
        if (strJ == null || strJ.length() == 0) {
            return false;
        }
        return XK.n.a.Q(strJ);
    }

    @Override // com.kakao.talk.drawer.model.b
    /* JADX INFO: renamed from: D */
    public long getExpiredTime() {
        return y2().getExpire();
    }

    public final boolean D2() {
        String path;
        String strZ = r0.a.z(j());
        if (StringsKt__StringsKt.z0(strZ) || (path = Uri.parse(strZ).getPath()) == null || StringsKt__StringsKt.z0(path)) {
            return false;
        }
        File file = new File(path);
        if (file.exists() && file.length() == y2().getSize()) {
            return true;
        }
        this.v.T("local_path");
        d.a.k2(this);
        return false;
    }

    @Deprecated
    public final boolean E2() {
        String path;
        if (StringsKt__StringsKt.z0(this.v.j()) || (path = Uri.parse(this.v.j()).getPath()) == null) {
            return false;
        }
        File file = new File(path);
        if (file.exists() && file.length() == y2().getSize()) {
            return true;
        }
        this.v.T("fUri");
        d.a.k2(this);
        return false;
    }

    @Deprecated
    public final boolean F2() {
        if (!f()) {
            return false;
        }
        File file = new File(this.v.m());
        if (file.exists() && file.length() == y2().getSize()) {
            return true;
        }
        this.v.T("local_path");
        d.a.k2(this);
        return false;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String G0(boolean narrative, boolean maskSpoiler) {
        String str = App.I.a().getString(2132020637) + ": " + getDisplayMessage();
        Intrinsics.i(str, "toString(...)");
        return str;
    }

    public final boolean G2() {
        return D2() || E2() || F2();
    }

    /* JADX INFO: renamed from: H2, reason: from getter */
    public final boolean getIsForwardable() {
        return this.isForwardable;
    }

    public final void J2(boolean z) {
        this.isForwardable = z;
    }

    public final void K2(final C1927c item, final Map<String, String> metaDataMap) {
        Intrinsics.j(item, "item");
        Intrinsics.j(metaDataMap, "metaDataMap");
        a0.a.q(new c(), new a0.d() { // from class: hs.e0
            public final void onResult(Object obj) {
                com.kakao.talk.db.model.chatlog.g.L2(metaDataMap, item, (Boolean) obj);
            }
        });
    }

    @Override // com.kakao.talk.drawer.model.b
    public L0 M() {
        return b.a.a(this);
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String Q0() {
        return H.i(h(), j(), String.valueOf(getChatRoomId()), Op.c.File.getValue(), false, 16, (Object) null);
    }

    public boolean S() {
        return false;
    }

    public c0 T() {
        return c0.FILE;
    }

    public boolean V() {
        return !Intrinsics.e(l(), Uri.EMPTY);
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
        return kw.b.FILE;
    }

    @Override // Xv.c
    public File d0() {
        String path;
        String strZ = r0.a.z(j());
        if (!StringsKt__StringsKt.z0(strZ) && (path = Uri.parse(strZ).getPath()) != null && !StringsKt__StringsKt.z0(path)) {
            File file = new File(path);
            if (file.exists() && file.length() == y2().getSize()) {
                return file;
            }
        }
        return z2();
    }

    @Override // com.kakao.talk.drawer.model.b
    public String f0() {
        return r0.a.z(j());
    }

    @Override // com.kakao.talk.drawer.model.b
    public String getName() {
        return y2().getFileName();
    }

    @Override // com.kakao.talk.drawer.model.b, Xv.c
    public long getSize() {
        return y2().getSize();
    }

    @Override // Au.n
    /* JADX INFO: renamed from: i, reason: from getter */
    public boolean getBookmarked() {
        return this.bookmarked;
    }

    @Override // Au.s
    public boolean isExpired() {
        C2730t c2730tD0 = C2603J0.INSTANCE.j().d0(getChatRoomId());
        boolean zB = App.I.a().j().i().getDrawerUserInfo().b();
        if (y2().d()) {
            return ((c2730tD0 != null && c2730tD0.H2() && c2730tD0.B1()) || zB) ? false : true;
        }
        return false;
    }

    @Override // Xv.d
    public WarehouseKey j0() {
        return new WarehouseKey(String.valueOf(getId()), getId());
    }

    public Uri l() {
        Uri uriA2 = A2();
        Intrinsics.i(uriA2, "<get-mediaViewThumbnail>(...)");
        return uriA2;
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
        if (!(other instanceof g)) {
            return false;
        }
        g gVar = (g) other;
        return gVar.j0() == j0() && gVar.A() == A() && gVar.getBookmarked() == getBookmarked();
    }

    @Override // Au.n
    public Au.c p0() {
        return Au.c.FILE;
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
        return H.f(h(), j(), String.valueOf(getChatRoomId()), Op.c.File.getValue(), true);
    }

    @Override // Au.n
    public DrawerKey x() {
        return new DrawerKey(String.valueOf(getId()), getId(), getId());
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public void x0() {
        try {
            this.fileAttachment = new a(get_attachmentJson());
        } catch (JSONException unused) {
        }
    }

    public final XK.g x2() {
        String strJ = j();
        if (strJ == null || strJ.length() == 0) {
            return null;
        }
        return XK.n.a.C(strJ, getId());
    }

    public final a y2() {
        a aVar = this.fileAttachment;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.B("fileAttachment");
        return null;
    }

    @Deprecated
    public final File z2() {
        String path;
        File file = f() ? new File(this.v.m()) : (StringsKt__StringsKt.z0(this.v.j()) || (path = Uri.parse(this.v.j()).getPath()) == null) ? null : new File(path);
        if (file != null && file.exists() && file.length() == y2().getSize()) {
            return file;
        }
        return null;
    }
}
