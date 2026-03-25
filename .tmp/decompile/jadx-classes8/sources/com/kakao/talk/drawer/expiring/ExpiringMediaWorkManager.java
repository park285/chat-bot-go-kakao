package com.kakao.talk.drawer.expiring;

import L00.a1;
import V5.O;
import V5.d;
import V5.w;
import V5.y;
import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.c;
import as.AbstractC1644k;
import com.kakao.talk.application.App;
import com.kakao.talk.database.MasterDatabase;
import com.kakao.talk.db.model.chatlog.c;
import com.kakao.talk.drawer.DrawerFeature;
import com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager;
import com.kakao.talk.featureconfig.model.ExpiringMediaConfig;
import cs.C1916c;
import em.t;
import java.io.File;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.chrono.ChronoLocalDateTime;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONObject;
import ry0.C1155g;
import ry0.C1160l;
import ry0.C1560c;
import ry0.C2790h0;
import ry0.C3127g;
import ry0.InterfaceC1569i;
import ry0.InterfaceC1576a;
import ry0.M;

/* JADX INFO: compiled from: ExpiringMediaWorkManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 g2\u00020\u0001:\u0003QIAB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00120\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00120\u000f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0016J+\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00130\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\u000f2\u0006\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0082@¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u001eH\u0082@¢\u0006\u0004\b!\u0010\nJ\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J\u0018\u0010)\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020'H\u0082@¢\u0006\u0004\b)\u0010*J\u001e\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00130\u000f2\u0006\u0010,\u001a\u00020+H\u0082@¢\u0006\u0004\b-\u0010.J)\u00105\u001a\u0002042\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020/2\b\b\u0002\u00103\u001a\u000202H\u0002¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u0002082\u0006\u00107\u001a\u00020\u0013H\u0002¢\u0006\u0004\b9\u0010:J\u001f\u0010<\u001a\u0002082\u0006\u00107\u001a\u00020\u00132\u0006\u0010;\u001a\u000204H\u0002¢\u0006\u0004\b<\u0010=J\u0010\u0010>\u001a\u00020\u001eH\u0082@¢\u0006\u0004\b>\u0010\nJ\u0010\u0010?\u001a\u00020$H\u0096@¢\u0006\u0004\b?\u0010\nR\"\u0010G\u001a\u00020@8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010O\u001a\u00020H8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u001b\u0010U\u001a\u00020P8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u0014\u0010Y\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020Z0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u001b\u0010b\u001a\u00020^8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b_\u0010R\u001a\u0004\b`\u0010aR\u001b\u0010f\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bc\u0010R\u001a\u0004\bd\u0010e¨\u0006h"}, d2 = {"Lcom/kakao/talk/drawer/expiring/ExpiringMediaWorkManager;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Lcom/kakao/talk/drawer/expiring/ExpiringMediaWorkManager$c;", "M", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "expiringState", "Lcom/kakao/talk/drawer/expiring/ExpiringMediaWorkManager$b;", "s", "(Lcom/kakao/talk/drawer/expiring/ExpiringMediaWorkManager$c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/kakao/talk/db/model/chatlog/m;", "multiPhotos", "Lkotlin/Pair;", "Lcom/kakao/talk/db/model/chatlog/c;", "", "v", "(Ljava/util/List;)Ljava/util/List;", "otherMedias", "t", "chatLogs", "y", "(Ljava/util/List;Lcom/kakao/talk/drawer/expiring/ExpiringMediaWorkManager$c;)Ljava/util/List;", "Lcom/kakao/talk/drawer/expiring/ExpiringMediaWorkManager$b$b;", "processData", "", "N", "(Lcom/kakao/talk/drawer/expiring/ExpiringMediaWorkManager$b$b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "P", "", "exception", "Landroidx/work/c$a;", "I", "(Ljava/lang/Throwable;)Landroidx/work/c$a;", "Lcom/kakao/talk/drawer/expiring/ExpiringMediaWorkManager$b$a;", "logData", "O", "(Lcom/kakao/talk/drawer/expiring/ExpiringMediaWorkManager$b$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kakao/talk/featureconfig/model/ExpiringMediaConfig;", "policy", "G", "(Lcom/kakao/talk/featureconfig/model/ExpiringMediaConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "offsetDays", "durationDays", "Ljava/time/ZoneId;", "zone", "Lkotlin/ranges/LongRange;", "D", "(JJLjava/time/ZoneId;)Lkotlin/ranges/LongRange;", "chatLog", "", "L", "(Lcom/kakao/talk/db/model/chatlog/c;)Z", "expireTarget", "q", "(Lcom/kakao/talk/db/model/chatlog/c;Lkotlin/ranges/LongRange;)Z", "Q", "doWork", "LZt/a;", "a", "LZt/a;", "z", "()LZt/a;", "setAlarmLogRepository", "(LZt/a;)V", "alarmLogRepository", "LrA/g;", "b", "LrA/g;", "B", "()LrA/g;", "setConfigRepository", "(LrA/g;)V", "configRepository", "Lcom/kakao/talk/drawer/expiring/a;", "c", "Lkotlin/Lazy;", "A", "()Lcom/kakao/talk/drawer/expiring/a;", "conditionChecker", "Las/k;", "d", "Las/k;", "chatLogDao", "", "e", "Ljava/util/List;", "mediaTypes", "Lcom/kakao/talk/drawer/DrawerFeature;", "f", "C", "()Lcom/kakao/talk/drawer/DrawerFeature;", "drawerFeature", "g", "J", "()Z", "isActiveDrawer", "h", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class ExpiringMediaWorkManager extends CoroutineWorker {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int i = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public InterfaceC1576a alarmLogRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public C3127g configRepository;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy conditionChecker;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final AbstractC1644k chatLogDao;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final List<Integer> mediaTypes;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Lazy drawerFeature;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Lazy isActiveDrawer;

    /* JADX INFO: renamed from: com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ExpiringMediaWorkManager.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/kakao/talk/drawer/expiring/ExpiringMediaWorkManager$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "LV5/O;", "a", "(Landroid/content/Context;)LV5/O;", "LV5/y;", "b", "()LV5/y;", "", "NORMAL_CHAT_ID_RANGE", "J", "EXPIRING_MEDIA_BUFFER_DAY", "EXPECTED_KAGE_EXPIRING_DAY", "", "TAG", "Ljava/lang/String;", "UNIQUE_WORK_NAME", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final O a(Context context) {
            Intrinsics.j(context, "context");
            return O.a.a(context);
        }

        public final y b() {
            return new y.a(ExpiringMediaWorkManager.class).a("ExpiringMediaWorkManager").k(new d.a().b(w.NOT_REQUIRED).a()).b();
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager$b, reason: from toString */
    /* JADX INFO: compiled from: ExpiringMediaWorkManager.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001:\u0002\u0014\u0012B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/kakao/talk/drawer/expiring/ExpiringMediaWorkManager$b;", "", "Lcom/kakao/talk/drawer/expiring/ExpiringMediaWorkManager$b$b;", "processData", "Lcom/kakao/talk/drawer/expiring/ExpiringMediaWorkManager$b$a;", "logData", "<init>", "(Lcom/kakao/talk/drawer/expiring/ExpiringMediaWorkManager$b$b;Lcom/kakao/talk/drawer/expiring/ExpiringMediaWorkManager$b$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kakao/talk/drawer/expiring/ExpiringMediaWorkManager$b$b;", "b", "()Lcom/kakao/talk/drawer/expiring/ExpiringMediaWorkManager$b$b;", "Lcom/kakao/talk/drawer/expiring/ExpiringMediaWorkManager$b$a;", "()Lcom/kakao/talk/drawer/expiring/ExpiringMediaWorkManager$b$a;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ExpiringMediaData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final ProcessData processData;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final LogData logData;

        /* JADX INFO: renamed from: com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager$b$a, reason: from toString */
        /* JADX INFO: compiled from: ExpiringMediaWorkManager.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001f\u001a\u0004\b!\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010\u0016R\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010\u0016R\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b\u001e\u0010\u0016R\u0017\u0010\u000b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b'\u0010\u001f\u001a\u0004\b(\u0010\u0016¨\u0006)"}, d2 = {"Lcom/kakao/talk/drawer/expiring/ExpiringMediaWorkManager$b$a;", "", "", "Lcom/kakao/talk/db/model/chatlog/c;", "otherMediasForLog", "", "policyMatchedCount", "filteredCount", "multiPhotosChatLogCount", "mediaTokenCount", "multiPhotoTokenCount", "idWithTokensSize", "<init>", "(Ljava/util/List;IIIIII)V", "Lcom/kakao/talk/drawer/expiring/ExpiringMediaWorkManager$c;", "expiringState", "", "a", "(Lcom/kakao/talk/drawer/expiring/ExpiringMediaWorkManager$c;)Ljava/lang/String;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "c", "()Ljava/util/List;", "b", "I", "getPolicyMatchedCount", "getFilteredCount", "d", "getMultiPhotosChatLogCount", "e", "getMediaTokenCount", "f", "g", "getIdWithTokensSize", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final /* data */ class LogData {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final List<com.kakao.talk.db.model.chatlog.c> otherMediasForLog;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final int policyMatchedCount;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            public final int filteredCount;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
            public final int multiPhotosChatLogCount;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
            public final int mediaTokenCount;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
            public final int multiPhotoTokenCount;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
            public final int idWithTokensSize;

            /* JADX WARN: Multi-variable type inference failed */
            public LogData(List<? extends com.kakao.talk.db.model.chatlog.c> list, int i, int i2, int i3, int i4, int i5, int i6) {
                Intrinsics.j(list, "otherMediasForLog");
                this.otherMediasForLog = list;
                this.policyMatchedCount = i;
                this.filteredCount = i2;
                this.multiPhotosChatLogCount = i3;
                this.mediaTokenCount = i4;
                this.multiPhotoTokenCount = i5;
                this.idWithTokensSize = i6;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final String a(c expiringState) throws NoWhenBranchMatchedException {
                String str;
                Intrinsics.j(expiringState, "expiringState");
                if (expiringState instanceof c.b) {
                    str = "일반유저";
                } else {
                    if (!(expiringState instanceof c.a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    str = "서랍유저(백업중단:" + ((c.a) expiringState).getStoppedAt() + ")";
                }
                int i = this.policyMatchedCount;
                int i2 = this.filteredCount;
                int i3 = this.mediaTokenCount;
                int i4 = this.multiPhotoTokenCount;
                int i5 = this.multiPhotosChatLogCount;
                int i6 = this.idWithTokensSize;
                String strM = iy0.l.m("\n                    \n                1. 만료 범위안에 들어온 데이터(size : " + i + ")\n                2. 백업 상태별 필터링 후(size : " + i2 + ")\n                3. 원본 파일이 없는 데이터(size : " + i3 + ", multi : " + i4 + "(챗로그개수 : " + i5 + "))\n                4. 최종 만료 대상(size : " + i6 + ", 백업상태:" + str + ")\n                (최종) 챗로그 개수 : " + i3 + " + " + i5 + " = " + i2 + "\n                -> 원본파일이 없는 데이터(3번) + multi 챗로그 개수(3번) = 백업 상태별 필터링 후 데이터(2번)\n                (최종) 만료 미디어 개수 : " + i3 + " + " + i4 + " = " + i6 + "\n                -> 원본파일이 없는 데이터(3번) + multi 만료 미디어 개수(3번) = 최종 만료 대상(4번)\n                ");
                C1160l.b("RangeLog", strM);
                return strM;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final int getMultiPhotoTokenCount() {
                return this.multiPhotoTokenCount;
            }

            public final List<com.kakao.talk.db.model.chatlog.c> c() {
                return this.otherMediasForLog;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof LogData)) {
                    return false;
                }
                LogData logData = (LogData) other;
                return Intrinsics.e(this.otherMediasForLog, logData.otherMediasForLog) && this.policyMatchedCount == logData.policyMatchedCount && this.filteredCount == logData.filteredCount && this.multiPhotosChatLogCount == logData.multiPhotosChatLogCount && this.mediaTokenCount == logData.mediaTokenCount && this.multiPhotoTokenCount == logData.multiPhotoTokenCount && this.idWithTokensSize == logData.idWithTokensSize;
            }

            public int hashCode() {
                return (((((((((((this.otherMediasForLog.hashCode() * 31) + Integer.hashCode(this.policyMatchedCount)) * 31) + Integer.hashCode(this.filteredCount)) * 31) + Integer.hashCode(this.multiPhotosChatLogCount)) * 31) + Integer.hashCode(this.mediaTokenCount)) * 31) + Integer.hashCode(this.multiPhotoTokenCount)) * 31) + Integer.hashCode(this.idWithTokensSize);
            }

            public String toString() {
                return "LogData(otherMediasForLog=" + this.otherMediasForLog + ", policyMatchedCount=" + this.policyMatchedCount + ", filteredCount=" + this.filteredCount + ", multiPhotosChatLogCount=" + this.multiPhotosChatLogCount + ", mediaTokenCount=" + this.mediaTokenCount + ", multiPhotoTokenCount=" + this.multiPhotoTokenCount + ", idWithTokensSize=" + this.idWithTokensSize + ")";
            }
        }

        /* JADX INFO: renamed from: com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager$b$b, reason: collision with other inner class name and from toString */
        /* JADX INFO: compiled from: ExpiringMediaWorkManager.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R)\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/kakao/talk/drawer/expiring/ExpiringMediaWorkManager$b$b;", "", "", "Lkotlin/Pair;", "Lcom/kakao/talk/db/model/chatlog/c;", "", "chatLogWithTokens", "<init>", "(Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class ProcessData {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final List<Pair<com.kakao.talk.db.model.chatlog.c, String>> chatLogWithTokens;

            public ProcessData(List<? extends Pair<? extends com.kakao.talk.db.model.chatlog.c, String>> list) {
                Intrinsics.j(list, "chatLogWithTokens");
                this.chatLogWithTokens = list;
            }

            public final List<Pair<com.kakao.talk.db.model.chatlog.c, String>> a() {
                return this.chatLogWithTokens;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ProcessData) && Intrinsics.e(this.chatLogWithTokens, ((ProcessData) other).chatLogWithTokens);
            }

            public int hashCode() {
                return this.chatLogWithTokens.hashCode();
            }

            public String toString() {
                return "ProcessData(chatLogWithTokens=" + this.chatLogWithTokens + ")";
            }
        }

        public ExpiringMediaData(ProcessData processData, LogData logData) {
            Intrinsics.j(processData, "processData");
            Intrinsics.j(logData, "logData");
            this.processData = processData;
            this.logData = logData;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final LogData getLogData() {
            return this.logData;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final ProcessData getProcessData() {
            return this.processData;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExpiringMediaData)) {
                return false;
            }
            ExpiringMediaData expiringMediaData = (ExpiringMediaData) other;
            return Intrinsics.e(this.processData, expiringMediaData.processData) && Intrinsics.e(this.logData, expiringMediaData.logData);
        }

        public int hashCode() {
            return (this.processData.hashCode() * 31) + this.logData.hashCode();
        }

        public String toString() {
            return "ExpiringMediaData(processData=" + this.processData + ", logData=" + this.logData + ")";
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaWorkManager.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0002\t\u0006B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/kakao/talk/drawer/expiring/ExpiringMediaWorkManager$c;", "", "Lcom/kakao/talk/featureconfig/model/ExpiringMediaConfig;", "response", "<init>", "(Lcom/kakao/talk/featureconfig/model/ExpiringMediaConfig;)V", "a", "Lcom/kakao/talk/featureconfig/model/ExpiringMediaConfig;", "()Lcom/kakao/talk/featureconfig/model/ExpiringMediaConfig;", "b", "Lcom/kakao/talk/drawer/expiring/ExpiringMediaWorkManager$c$a;", "Lcom/kakao/talk/drawer/expiring/ExpiringMediaWorkManager$c$b;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final ExpiringMediaConfig response;

        /* JADX INFO: compiled from: ExpiringMediaWorkManager.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/kakao/talk/drawer/expiring/ExpiringMediaWorkManager$c$a;", "Lcom/kakao/talk/drawer/expiring/ExpiringMediaWorkManager$c;", "Lcom/kakao/talk/featureconfig/model/ExpiringMediaConfig;", "response", "", "stoppedAt", "<init>", "(Lcom/kakao/talk/featureconfig/model/ExpiringMediaConfig;J)V", "b", "J", "()J", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a extends c {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public final long stoppedAt;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ExpiringMediaConfig expiringMediaConfig, long j) {
                super(expiringMediaConfig, null);
                Intrinsics.j(expiringMediaConfig, "response");
                this.stoppedAt = j;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final long getStoppedAt() {
                return this.stoppedAt;
            }
        }

        /* JADX INFO: compiled from: ExpiringMediaWorkManager.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/kakao/talk/drawer/expiring/ExpiringMediaWorkManager$c$b;", "Lcom/kakao/talk/drawer/expiring/ExpiringMediaWorkManager$c;", "Lcom/kakao/talk/featureconfig/model/ExpiringMediaConfig;", "response", "<init>", "(Lcom/kakao/talk/featureconfig/model/ExpiringMediaConfig;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class b extends c {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(ExpiringMediaConfig expiringMediaConfig) {
                super(expiringMediaConfig, null);
                Intrinsics.j(expiringMediaConfig, "response");
            }
        }

        public /* synthetic */ c(ExpiringMediaConfig expiringMediaConfig, DefaultConstructorMarker defaultConstructorMarker) {
            this(expiringMediaConfig);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ExpiringMediaConfig getResponse() {
            return this.response;
        }

        public c(ExpiringMediaConfig expiringMediaConfig) {
            this.response = expiringMediaConfig;
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaWorkManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager", f = "ExpiringMediaWorkManager.kt", l = {139}, m = "collectExpiringMediaData")
    public static final class d extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return ExpiringMediaWorkManager.this.s(null, this);
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaWorkManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function1<com.kakao.talk.db.model.chatlog.c, Boolean> {
        public e(Object obj) {
            super(1, obj, ExpiringMediaWorkManager.class, "isMediaFileExist", "isMediaFileExist(Lcom/kakao/talk/db/model/chatlog/ChatLog;)Z", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(com.kakao.talk.db.model.chatlog.c cVar) {
            Intrinsics.j(cVar, "p0");
            return Boolean.valueOf(((ExpiringMediaWorkManager) ((CallableReference) this).receiver).L(cVar));
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaWorkManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager", f = "ExpiringMediaWorkManager.kt", l = {77}, m = "doWork")
    public static final class f extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return ExpiringMediaWorkManager.this.doWork(this);
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaWorkManager.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lry0/M;", "Landroidx/work/c$a;", "Lkotlin/jvm/internal/EnhancedNullability;", "<anonymous>", "(Lry0/M;)Landroidx/work/c$a;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager$doWork$2", f = "ExpiringMediaWorkManager.kt", l = {80, 83, 96, 99, 102, 105, 108, 111, 117}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class g extends SuspendLambda implements Function2<M, Continuation<? super c.a>, Object> {
        public Object C;
        public int D;
        public /* synthetic */ Object E;

        public g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = ExpiringMediaWorkManager.this.new g(continuation);
            gVar.E = obj;
            return gVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:67:0x015a, code lost:
        
            if (r8.Q(r7) == r0) goto L68;
         */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0093  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0095  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00d2  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00d4  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00e6  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00e8 A[Catch: all -> 0x001c, PHI: r1 r3
          0x00e8: PHI (r1v22 com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager$b) = 
          (r1v19 com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager$b)
          (r1v24 com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager$b)
         binds: [B:45:0x00e4, B:21:0x0046] A[DONT_GENERATE, DONT_INLINE]
          0x00e8: PHI (r3v9 com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager) = 
          (r3v6 com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager)
          (r3v11 com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager)
         binds: [B:45:0x00e4, B:21:0x0046] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x001c, blocks: (B:7:0x0017, B:60:0x0129, B:12:0x0023, B:57:0x011c, B:15:0x002c, B:54:0x010d, B:18:0x0039, B:50:0x00fa, B:21:0x0046, B:47:0x00e8, B:24:0x0053, B:44:0x00d5, B:27:0x0060, B:40:0x0099, B:30:0x0068, B:36:0x0084, B:33:0x0075), top: B:71:0x0007 }] */
        /* JADX WARN: Removed duplicated region for block: B:49:0x00f9  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x00fa A[Catch: all -> 0x001c, PHI: r1 r3
          0x00fa: PHI (r1v25 com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager$b) = 
          (r1v22 com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager$b)
          (r1v29 com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager$b)
         binds: [B:48:0x00f7, B:18:0x0039] A[DONT_GENERATE, DONT_INLINE]
          0x00fa: PHI (r3v12 com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager) = 
          (r3v9 com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager)
          (r3v14 com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager)
         binds: [B:48:0x00f7, B:18:0x0039] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x001c, blocks: (B:7:0x0017, B:60:0x0129, B:12:0x0023, B:57:0x011c, B:15:0x002c, B:54:0x010d, B:18:0x0039, B:50:0x00fa, B:21:0x0046, B:47:0x00e8, B:24:0x0053, B:44:0x00d5, B:27:0x0060, B:40:0x0099, B:30:0x0068, B:36:0x0084, B:33:0x0075), top: B:71:0x0007 }] */
        /* JADX WARN: Removed duplicated region for block: B:52:0x010b  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x010c  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x011b  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x011c A[Catch: all -> 0x001c, PHI: r1
          0x011c: PHI (r1v33 com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager) = 
          (r1v30 com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager)
          (r1v35 com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager)
         binds: [B:55:0x0119, B:12:0x0023] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x001c, blocks: (B:7:0x0017, B:60:0x0129, B:12:0x0023, B:57:0x011c, B:15:0x002c, B:54:0x010d, B:18:0x0039, B:50:0x00fa, B:21:0x0046, B:47:0x00e8, B:24:0x0053, B:44:0x00d5, B:27:0x0060, B:40:0x0099, B:30:0x0068, B:36:0x0084, B:33:0x0075), top: B:71:0x0007 }] */
        /* JADX WARN: Removed duplicated region for block: B:59:0x0128  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x0142  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                Method dump skipped, instruction units count: 378
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(M m, Continuation<? super c.a> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaWorkManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager", f = "ExpiringMediaWorkManager.kt", l = {387, 401, 420}, m = "getExpiringChatLogs")
    public static final class h extends ContinuationImpl {
        public Object C;
        public Object D;
        public long E;
        public long F;
        public /* synthetic */ Object G;
        public int I;

        public h(Continuation<? super h> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.G = obj;
            this.I |= Integer.MIN_VALUE;
            return ExpiringMediaWorkManager.this.G(null, this);
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaWorkManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class i extends AdaptedFunctionReference implements Function2<C1916c, Continuation<? super com.kakao.talk.db.model.chatlog.c>, Object>, SuspendFunction {
        public i(Object obj) {
            super(2, obj, c.Companion.class, "newInstance", "newInstance(Lcom/kakao/talk/database/entity/ChatLogEntity;)Lcom/kakao/talk/db/model/chatlog/ChatLog;", 4);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(C1916c c1916c, Continuation<? super com.kakao.talk.db.model.chatlog.c> continuation) {
            return ExpiringMediaWorkManager.H((c.Companion) ((AdaptedFunctionReference) this).receiver, c1916c, continuation);
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaWorkManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager", f = "ExpiringMediaWorkManager.kt", l = {123, 125, 126, 127, 130}, m = "performPreConditionChecks")
    public static final class j extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public j(Continuation<? super j> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return ExpiringMediaWorkManager.this.M(this);
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaWorkManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager", f = "ExpiringMediaWorkManager.kt", l = {239, 247, 248, 250}, m = "saveExpiringData")
    public static final class k extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public int F;
        public /* synthetic */ Object G;
        public int I;

        public k(Continuation<? super k> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.G = obj;
            this.I |= Integer.MIN_VALUE;
            return ExpiringMediaWorkManager.this.N(null, this);
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaWorkManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager", f = "ExpiringMediaWorkManager.kt", l = {360, 564}, m = "sendClientLog")
    public static final class l extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public Object F;
        public Object G;
        public Object H;
        public Object I;
        public Object J;
        public int K;
        public /* synthetic */ Object L;
        public int N;

        public l(Continuation<? super l> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.L = obj;
            this.N |= Integer.MIN_VALUE;
            return ExpiringMediaWorkManager.this.O(null, this);
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaWorkManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager", f = "ExpiringMediaWorkManager.kt", l = {503, 507}, m = "updateChatRoomListIfChanged")
    public static final class m extends ContinuationImpl {
        public boolean C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public m(Continuation<? super m> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return ExpiringMediaWorkManager.this.Q(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpiringMediaWorkManager(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        Intrinsics.j(context, "appContext");
        Intrinsics.j(workerParameters, "params");
        App.I.a().u().h(this);
        this.conditionChecker = LazyKt__LazyJVMKt.b(new Function0() { // from class: Vt.h
            public final Object invoke() {
                return ExpiringMediaWorkManager.w(this.C);
            }
        });
        this.chatLogDao = MasterDatabase.INSTANCE.c().P();
        this.mediaTypes = CollectionsKt.listOf(new Integer[]{Integer.valueOf(Op.c.Photo.getValue()), Integer.valueOf(Op.c.Video.getValue()), Integer.valueOf(Op.c.MultiPhoto.getValue()), Integer.valueOf(Op.c.Audio.getValue()), Integer.valueOf(Op.c.File.getValue())});
        this.drawerFeature = LazyKt__LazyJVMKt.b(new Function0() { // from class: Vt.i
            public final Object invoke() {
                return ExpiringMediaWorkManager.x();
            }
        });
        this.isActiveDrawer = LazyKt__LazyJVMKt.b(new Function0() { // from class: Vt.j
            public final Object invoke() {
                return Boolean.valueOf(ExpiringMediaWorkManager.K(this.C));
            }
        });
    }

    public static final long E(LocalDateTime localDateTime, ZoneId zoneId) {
        return localDateTime.withHour(23).withMinute(59).withSecond(59).withNano(999000000).atZone(zoneId).toInstant().toEpochMilli();
    }

    public static /* synthetic */ LongRange F(ExpiringMediaWorkManager expiringMediaWorkManager, long j2, long j3, ZoneId zoneId, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            zoneId = ZoneId.systemDefault();
        }
        return expiringMediaWorkManager.D(j2, j3, zoneId);
    }

    public static final /* synthetic */ Object H(c.Companion companion, C1916c c1916c, Continuation continuation) {
        return companion.v(c1916c);
    }

    public static final boolean K(ExpiringMediaWorkManager expiringMediaWorkManager) {
        return expiringMediaWorkManager.C().getDrawerUserInfo().b();
    }

    public static final long r(long j2) {
        return Instant.ofEpochSecond(j2).plus(14L, (TemporalUnit) ChronoUnit.DAYS).toEpochMilli();
    }

    public static final Pair u(com.kakao.talk.db.model.chatlog.c cVar) {
        Intrinsics.j(cVar, "it");
        return TuplesKt.a(cVar, cVar.R0());
    }

    public static final a w(ExpiringMediaWorkManager expiringMediaWorkManager) {
        return new a(expiringMediaWorkManager.z());
    }

    public static final DrawerFeature x() {
        return t.a().i();
    }

    public final a A() {
        return (a) this.conditionChecker.getValue();
    }

    public final C3127g B() {
        C3127g c3127g = this.configRepository;
        if (c3127g != null) {
            return c3127g;
        }
        Intrinsics.B("configRepository");
        return null;
    }

    public final DrawerFeature C() {
        return (DrawerFeature) this.drawerFeature.getValue();
    }

    public final LongRange D(long offsetDays, long durationDays, ZoneId zone) {
        LocalDateTime localDateTimeNow = LocalDateTime.now(zone);
        LocalDateTime localDateTimeAtStartOfDay = localDateTimeNow.toLocalDate().atStartOfDay();
        Intrinsics.g(localDateTimeNow);
        LocalDateTime localDateTimePlusDays = localDateTimeAtStartOfDay.plusDays(offsetDays);
        Intrinsics.i(localDateTimePlusDays, "plusDays(...)");
        LocalDateTime localDateTime = (LocalDateTime) px0.d.m(localDateTimeNow, localDateTimePlusDays);
        LocalDateTime localDateTimePlusDays2 = localDateTime.plusDays(durationDays - 1);
        long epochMilli = localDateTime.atZone(zone).toInstant().toEpochMilli();
        Intrinsics.g(localDateTimePlusDays2);
        long jE = E(localDateTimePlusDays2, zone);
        C1160l.b("만료 범위", iy0.l.o("\n                | today : " + localDateTimeNow + "\n                | startMillis : " + localDateTime + " \n                | endMillis : " + Instant.ofEpochMilli(jE).atZone(zone).toLocalDateTime() + "\n                | d : " + offsetDays + "\n                | e : " + durationDays + "\n            ", (String) null, 1, (Object) null));
        return new LongRange(epochMilli, jE);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0121 A[PHI: r0 r1 r14
      0x0121: PHI (r0v4 kotlin.ranges.LongRange) = (r0v2 kotlin.ranges.LongRange), (r0v9 kotlin.ranges.LongRange) binds: [B:29:0x011e, B:17:0x0046] A[DONT_GENERATE, DONT_INLINE]
      0x0121: PHI (r1v23 java.lang.Object) = (r1v20 java.lang.Object), (r1v1 java.lang.Object) binds: [B:29:0x011e, B:17:0x0046] A[DONT_GENERATE, DONT_INLINE]
      0x0121: PHI (r14v1 com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager) = 
      (r14v0 com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager)
      (r14v2 com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager)
     binds: [B:29:0x011e, B:17:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object G(com.kakao.talk.featureconfig.model.ExpiringMediaConfig r23, kotlin.coroutines.Continuation<? super java.util.List<? extends com.kakao.talk.db.model.chatlog.c>> r24) {
        /*
            Method dump skipped, instruction units count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager.G(com.kakao.talk.featureconfig.model.ExpiringMediaConfig, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final c.a I(Throwable exception) {
        if (exception instanceof ExpiringMediaException) {
            StackTraceElement[] stackTrace = ((ExpiringMediaException) exception).getStackTrace();
            Intrinsics.i(stackTrace, "getStackTrace(...)");
            StackTraceElement stackTraceElement = (StackTraceElement) ArraysKt___ArraysKt.z0(stackTrace);
            C1160l.b(String.valueOf(stackTraceElement != null ? stackTraceElement.getMethodName() : null), String.valueOf(exception.getMessage()));
            c.a aVarE = c.a.e();
            Intrinsics.g(aVarE);
            return aVarE;
        }
        if (exception instanceof CancellationException) {
            C1160l.b("Cancellation", String.valueOf(exception.getMessage()));
            c.a aVarE2 = c.a.e();
            Intrinsics.g(aVarE2);
            return aVarE2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("재시도 된 횟수 : " + getRunAttemptCount());
        sb.append('\n');
        sb.append("인스턴스 : " + this);
        sb.append('\n');
        sb.append("checker 초기화된 시간 : " + A().p());
        sb.append('\n');
        sb.append("현재 시간 : " + LocalDateTime.now());
        sb.append('\n');
        sb.append("checker 초기화된 zone : " + A().q());
        sb.append('\n');
        sb.append("현재 zone " + ZoneId.systemDefault());
        sb.append('\n');
        sb.append(String.valueOf(exception));
        sb.append('\n');
        String string = sb.toString();
        C1160l.b("진짜 실패", string);
        InterfaceC1569i.a.a(C1560c.a, new ExpiringMediaNonCrashException(string, exception), null, 2, null);
        c.a aVarA = c.a.a();
        Intrinsics.g(aVarA);
        return aVarA;
    }

    public final boolean J() {
        return ((Boolean) this.isActiveDrawer.getValue()).booleanValue();
    }

    public final boolean L(com.kakao.talk.db.model.chatlog.c chatLog) {
        File fileP0 = chatLog.P0();
        return (fileP0 == null || a1.a(fileP0) == null) ? false : true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.SerializationException */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ee, code lost:
    
        if (r9 == r1) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c0 A[PHI: r2 r8
      0x00c0: PHI (r2v7 com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager) = 
      (r2v6 com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager)
      (r2v13 com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager)
     binds: [B:30:0x00bd, B:19:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x00c0: PHI (r8v4 com.kakao.talk.featureconfig.model.ExpiringMediaConfig) = 
      (r8v3 com.kakao.talk.featureconfig.model.ExpiringMediaConfig)
      (r8v12 com.kakao.talk.featureconfig.model.ExpiringMediaConfig)
     binds: [B:30:0x00bd, B:19:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d9 A[PHI: r2 r8
      0x00d9: PHI (r2v8 com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager) = 
      (r2v7 com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager)
      (r2v15 com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager)
     binds: [B:33:0x00d6, B:18:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x00d9: PHI (r8v5 com.kakao.talk.featureconfig.model.ExpiringMediaConfig) = 
      (r8v4 com.kakao.talk.featureconfig.model.ExpiringMediaConfig)
      (r8v14 com.kakao.talk.featureconfig.model.ExpiringMediaConfig)
     binds: [B:33:0x00d6, B:18:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object M(kotlin.coroutines.Continuation<? super com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager.c> r9) throws kotlinx.serialization.SerializationException {
        /*
            Method dump skipped, instruction units count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager.M(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.SerializationException */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0139, code lost:
    
        if (r1.I(r0, r8) != r2) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object N(com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager.ExpiringMediaData.ProcessData r21, kotlin.coroutines.Continuation<? super kotlin.Unit> r22) throws kotlinx.serialization.SerializationException {
        /*
            Method dump skipped, instruction units count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager.N(com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager$b$b, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.SerializationException */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object O(com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager.ExpiringMediaData.LogData r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) throws kotlinx.serialization.SerializationException {
        /*
            Method dump skipped, instruction units count: 629
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager.O(com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager$b$a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object P(Continuation<? super Unit> continuation) {
        Context applicationContext = getApplicationContext();
        Intrinsics.i(applicationContext, "getApplicationContext(...)");
        com.kakao.talk.notification.a.q(applicationContext);
        Object objJ = C1155g.C.J(A().o(), continuation);
        return objJ == rx0.a.f() ? objJ : Unit.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0083, code lost:
    
        if (r7.emit(r8, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Q(kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager.m
            if (r0 == 0) goto L13
            r0 = r8
            com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager$m r0 = (com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager.m) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager$m r0 = new com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager$m
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.b(r8)
            goto L86
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            boolean r7 = r0.C
            java.lang.Object r2 = r0.D
            Vt.g r2 = (ry0.C1155g) r2
            kotlin.ResultKt.b(r8)
            goto L5b
        L3e:
            kotlin.ResultKt.b(r8)
            Vt.g r2 = ry0.C1155g.C
            boolean r8 = r2.j()
            Zt.a r7 = r7.z()
            r0.D = r2
            r0.C = r8
            r0.G = r4
            java.lang.Object r7 = r7.f(r0)
            if (r7 != r1) goto L58
            goto L85
        L58:
            r6 = r8
            r8 = r7
            r7 = r6
        L5b:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            r2.E(r8)
            Vt.g r8 = ry0.C1155g.C
            boolean r8 = r8.j()
            if (r7 == r8) goto L89
            hp.L0$a r7 = ry0.AbstractC2608L0.INSTANCE
            uy0.C r7 = r7.c()
            long r4 = java.lang.System.currentTimeMillis()
            java.lang.Long r8 = kotlin.coroutines.jvm.internal.Boxing.e(r4)
            r2 = 0
            r0.D = r2
            r0.G = r3
            java.lang.Object r7 = r7.emit(r8, r0)
            if (r7 != r1) goto L86
        L85:
            return r1
        L86:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        L89:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager.Q(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doWork(kotlin.coroutines.Continuation<? super androidx.work.c.a> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager.f
            if (r0 == 0) goto L13
            r0 = r6
            com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager$f r0 = (com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager.f) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager$f r0 = new com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager$f
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r6)
            goto L52
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.b(r6)
            ry0.K r6 = ry0.d0.b()
            ry0.L r2 = new ry0.L
            java.lang.String r4 = "ExpiringMediaWorkManager"
            r2.<init>(r4)
            kotlin.coroutines.CoroutineContext r6 = r6.plus(r2)
            com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager$g r2 = new com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager$g
            r4 = 0
            r2.<init>(r4)
            r0.E = r3
            java.lang.Object r6 = ry0.i.g(r6, r2, r0)
            if (r6 != r1) goto L52
            return r1
        L52:
            java.lang.String r5 = "withContext(...)"
            kotlin.jvm.internal.Intrinsics.i(r6, r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager.doWork(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean q(com.kakao.talk.db.model.chatlog.c chatLog, LongRange expireTarget) {
        long jR = r(chatLog.getCreatedAt());
        JSONObject jSONObject = chatLog.get_attachmentJson();
        if (jSONObject != null) {
            jR = jSONObject.optLong("expire", jR);
        }
        ChronoLocalDateTime<LocalDate> localDateTime = Instant.ofEpochMilli(jR).atZone(ZoneId.systemDefault()).toLocalDateTime();
        long jG = expireTarget.g();
        boolean z = false;
        if (jR <= expireTarget.j() && jG <= jR) {
            z = true;
        }
        iy0.l.o("\n                | 📦\n                | chatId : " + chatLog.getChatRoomId() + "\n                | createdAt : " + Instant.ofEpochSecond(chatLog.getCreatedAt()).atZone(ZoneId.systemDefault()).toLocalDateTime() + "\n                | expire=(" + localDateTime + ") \n                | inTargetRange=" + z + " \n                | Type=" + Op.c.INSTANCE.b(chatLog.getType()) + "\n                |\n            ", (String) null, 1, (Object) null);
        return z;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager.c r14, kotlin.coroutines.Continuation<? super com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager.ExpiringMediaData> r15) throws kotlin.NoWhenBranchMatchedException {
        /*
            r13 = this;
            boolean r0 = r15 instanceof com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager.d
            if (r0 == 0) goto L13
            r0 = r15
            com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager$d r0 = (com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager.d) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager$d r0 = new com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager$d
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r13 = r0.D
            r14 = r13
            com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager$c r14 = (com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager.c) r14
            java.lang.Object r13 = r0.C
            com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager r13 = (com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager) r13
            kotlin.ResultKt.b(r15)
            goto L4e
        L32:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L3a:
            kotlin.ResultKt.b(r15)
            com.kakao.talk.featureconfig.model.ExpiringMediaConfig r15 = r14.getResponse()
            r0.C = r13
            r0.D = r14
            r0.G = r3
            java.lang.Object r15 = r13.G(r15, r0)
            if (r15 != r1) goto L4e
            return r1
        L4e:
            java.util.List r15 = (java.util.List) r15
            java.util.List r14 = r13.y(r15, r14)
            r0 = r14
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r2 = r0.iterator()
        L60:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L72
            java.lang.Object r3 = r2.next()
            boolean r4 = r3 instanceof com.kakao.talk.db.model.chatlog.m
            if (r4 == 0) goto L60
            r1.add(r3)
            goto L60
        L72:
            java.util.List r6 = kotlin.collections.CollectionsKt.minus(r0, r1)
            java.util.List r0 = r13.v(r1)
            java.util.List r13 = r13.t(r6)
            r2 = r0
            java.util.Collection r2 = (java.util.Collection) r2
            r3 = r13
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.List r2 = kotlin.collections.CollectionsKt.plus(r2, r3)
            com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager$b r3 = new com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager$b
            com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager$b$b r4 = new com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager$b$b
            r4.<init>(r2)
            com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager$b$a r5 = new com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager$b$a
            int r7 = r15.size()
            int r8 = r14.size()
            int r9 = r1.size()
            int r10 = r13.size()
            int r11 = r0.size()
            int r12 = r2.size()
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            r3.<init>(r4, r5)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager.s(com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager$c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final List<Pair<com.kakao.talk.db.model.chatlog.c, String>> t(List<? extends com.kakao.talk.db.model.chatlog.c> otherMedias) {
        return SequencesKt___SequencesKt.s0(SequencesKt___SequencesKt.e0(SequencesKt___SequencesKt.S(CollectionsKt.asSequence(otherMedias), new e(this)), new Function1() { // from class: Vt.k
            public final Object invoke(Object obj) {
                return ExpiringMediaWorkManager.u((com.kakao.talk.db.model.chatlog.c) obj);
            }
        }));
    }

    public final List<Pair<com.kakao.talk.db.model.chatlog.c, String>> v(List<com.kakao.talk.db.model.chatlog.m> multiPhotos) {
        ArrayList arrayList = new ArrayList();
        for (com.kakao.talk.db.model.chatlog.m mVar : multiPhotos) {
            IntRange intRangeE = kotlin.ranges.b.E(0, C2790h0.c(mVar));
            ArrayList arrayList2 = new ArrayList();
            IntIterator it = intRangeE.iterator();
            while (it.hasNext()) {
                int iA = it.a();
                Pair pairA = a1.a(mVar.y2(iA)) == null ? TuplesKt.a(mVar, mVar.L2(iA)) : null;
                if (pairA != null) {
                    arrayList2.add(pairA);
                }
            }
            kotlin.collections.l.addAll(arrayList, arrayList2);
        }
        return arrayList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final List<com.kakao.talk.db.model.chatlog.c> y(List<? extends com.kakao.talk.db.model.chatlog.c> chatLogs, c expiringState) throws NoWhenBranchMatchedException {
        if (expiringState instanceof c.b) {
            return chatLogs;
        }
        if (!(expiringState instanceof c.a)) {
            throw new NoWhenBranchMatchedException();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : chatLogs) {
            if (((com.kakao.talk.db.model.chatlog.c) obj).getCreatedAt() > ((c.a) expiringState).getStoppedAt()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final InterfaceC1576a z() {
        InterfaceC1576a interfaceC1576a = this.alarmLogRepository;
        if (interfaceC1576a != null) {
            return interfaceC1576a;
        }
        Intrinsics.B("alarmLogRepository");
        return null;
    }
}
