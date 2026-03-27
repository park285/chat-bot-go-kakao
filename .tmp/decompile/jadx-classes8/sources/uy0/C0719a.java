package uy0;

import L00.a1;
import Op.c;
import Rj.k;
import as.AbstractC1644k;
import com.kakao.talk.database.MasterDatabase;
import com.kakao.talk.db.model.chatlog.c;
import com.kakao.talk.db.model.chatlog.g;
import com.kakao.talk.db.model.chatlog.m;
import cs.C1916c;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.i;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.b;
import org.json.JSONObject;
import ry0.C2790h0;
import ry0.d0;

/* JADX INFO: renamed from: Hv.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CountBackupableMediaUseCase.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0003\u0016\u0017\u0014B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r*\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u00020\u0011*\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"LHv/a;", "", "Las/k;", "chatLogDao", "<init>", "(Las/k;)V", "LHv/a$b;", "params", "Luy0/g;", "LHv/a$c;", "e", "(LHv/a$b;)Luy0/g;", "Lcom/kakao/talk/db/model/chatlog/c;", "", "", "d", "(Lcom/kakao/talk/db/model/chatlog/c;)Ljava/util/List;", "", "f", "(Lcom/kakao/talk/db/model/chatlog/c;LHv/a$b;)Z", "a", "Las/k;", "b", "c", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0719a {
    public static final int c = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final AbstractC1644k chatLogDao;

    /* JADX INFO: renamed from: Hv.a$c, reason: from toString */
    /* JADX INFO: compiled from: CountBackupableMediaUseCase.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0012\u0010\r¨\u0006\u0018"}, d2 = {"LHv/a$c;", "", "", "mediaFileCount", "", "mediaFileSize", "expiredMediaFileCount", "<init>", "(IJI)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "J", "c", "()J", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Progress {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int mediaFileCount;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final long mediaFileSize;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final int expiredMediaFileCount;

        public Progress(int i, long j, int i2) {
            this.mediaFileCount = i;
            this.mediaFileSize = j;
            this.expiredMediaFileCount = i2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getExpiredMediaFileCount() {
            return this.expiredMediaFileCount;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getMediaFileCount() {
            return this.mediaFileCount;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final long getMediaFileSize() {
            return this.mediaFileSize;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Progress)) {
                return false;
            }
            Progress progress = (Progress) other;
            return this.mediaFileCount == progress.mediaFileCount && this.mediaFileSize == progress.mediaFileSize && this.expiredMediaFileCount == progress.expiredMediaFileCount;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.mediaFileCount) * 31) + Long.hashCode(this.mediaFileSize)) * 31) + Integer.hashCode(this.expiredMediaFileCount);
        }

        public String toString() {
            return "Progress(mediaFileCount=" + this.mediaFileCount + ", mediaFileSize=" + this.mediaFileSize + ", expiredMediaFileCount=" + this.expiredMediaFileCount + ")";
        }
    }

    /* JADX INFO: renamed from: Hv.a$d */
    /* JADX INFO: compiled from: CountBackupableMediaUseCase.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.MultiPhoto.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.File.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.Photo.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[c.Video.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[c.Audio.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[c.Text.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: renamed from: Hv.a$e, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: CountBackupableMediaUseCase.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Luy0/h;", "LHv/a$c;", "", "<anonymous>", "(Luy0/h;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.usecase.CountBackupableMediaUseCase$invoke$1", f = "CountBackupableMediaUseCase.kt", l = {51, 59, 72, 83}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class h extends SuspendLambda implements Function2<uy0.h<? super Progress>, Continuation<? super Unit>, Object> {
        public Object C;
        public Object D;
        public Object E;
        public Object F;
        public Object G;
        public int H;
        public /* synthetic */ Object I;
        public final /* synthetic */ Params J;
        public final /* synthetic */ C0719a K;

        /* JADX INFO: renamed from: Hv.a$e$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CountBackupableMediaUseCase.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class C0044a extends AdaptedFunctionReference implements Function2<C1916c, Continuation<? super com.kakao.talk.db.model.chatlog.c>, Object>, SuspendFunction {
            public C0044a(Object obj) {
                super(2, obj, c.Companion.class, "newInstance", "newInstance(Lcom/kakao/talk/database/entity/ChatLogEntity;)Lcom/kakao/talk/db/model/chatlog/ChatLog;", 4);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(C1916c c1916c, Continuation<? super com.kakao.talk.db.model.chatlog.c> continuation) {
                return h.b((c.Companion) ((AdaptedFunctionReference) this).receiver, c1916c, continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Params params, C0719a c0719a, Continuation<? super h> continuation) {
            super(2, continuation);
            this.J = params;
            this.K = c0719a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ Object b(c.Companion companion, C1916c c1916c, Continuation continuation) {
            return companion.v(c1916c);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h hVar = new h(this.J, this.K, continuation);
            hVar.I = obj;
            return hVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x00b4  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x00fd  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0144  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0185  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x01d8  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x01e9  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x01d8 -> B:44:0x01dc). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r23) {
            /*
                Method dump skipped, instruction units count: 500
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: uy0.C0719a.h.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(uy0.h<? super Progress> hVar, Continuation<? super Unit> continuation) {
            return create(hVar, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0719a() {
        AbstractC1644k abstractC1644k = null;
        this(abstractC1644k, 1, abstractC1644k);
    }

    public final List<Long> d(com.kakao.talk.db.model.chatlog.c cVar) {
        File fileA;
        File fileD0;
        k kVarA;
        File fileA2;
        switch (d.a[cVar.v().ordinal()]) {
            case 1:
                m mVar = cVar instanceof m ? (m) cVar : null;
                if (mVar != null) {
                    IntRange intRangeE = b.E(0, C2790h0.c(mVar));
                    ArrayList arrayList = new ArrayList();
                    IntIterator it = intRangeE.iterator();
                    while (it.hasNext()) {
                        int iA = it.a();
                        File fileY2 = mVar.y2(iA);
                        if (fileY2 == null || (fileA = a1.a(fileY2)) == null) {
                            File fileI2 = mVar.I2(iA);
                            fileA = fileI2 != null ? a1.a(fileI2) : null;
                        }
                        Long lValueOf = fileA != null ? Long.valueOf(fileA.length()) : null;
                        if (lValueOf != null) {
                            arrayList.add(lValueOf);
                        }
                    }
                }
                break;
            case 2:
                kVarA = cVar instanceof g ? (g) cVar : null;
                if (kVarA == null || (fileD0 = kVarA.d0()) == null || (r4 = i.listOf(Long.valueOf(fileD0.length()))) == null) {
                }
                break;
            case 3:
                File fileP0 = cVar.P0();
                if (fileP0 == null || (kVarA = a1.a(fileP0)) == null) {
                    File fileT1 = cVar.t1();
                    if (fileT1 != null) {
                        kVarA = a1.a(fileT1);
                    }
                } else {
                    kVarA = kVarA;
                }
                if (kVarA == null || (r4 = i.listOf(Long.valueOf(kVarA.length()))) == null) {
                }
                break;
            case 4:
            case 5:
            case 6:
                if (cVar.j().length() != 0) {
                    File fileP02 = cVar.P0();
                    if (fileP02 == null || (fileA2 = a1.a(fileP02)) == null || (r4 = i.listOf(Long.valueOf(fileA2.length()))) == null) {
                    }
                }
                break;
        }
        return CollectionsKt.emptyList();
    }

    public final g<Progress> e(Params params) {
        Intrinsics.j(params, "params");
        return i.V(i.R(new h(params, this, null)), d0.b());
    }

    public final boolean f(com.kakao.talk.db.model.chatlog.c cVar, Params params) {
        long jOptLong;
        Long overrideExpireAtMillis = params.getOverrideExpireAtMillis();
        if (overrideExpireAtMillis != null) {
            jOptLong = overrideExpireAtMillis.longValue();
        } else {
            long createdAt = (((long) cVar.getCreatedAt()) + (params.getExpireDays() * ((long) 86400))) * 1000;
            JSONObject jSONObject = cVar.get_attachmentJson();
            jOptLong = jSONObject != null ? jSONObject.optLong("expire", createdAt) : createdAt;
        }
        return System.currentTimeMillis() > jOptLong;
    }

    public C0719a(AbstractC1644k abstractC1644k) {
        Intrinsics.j(abstractC1644k, "chatLogDao");
        this.chatLogDao = abstractC1644k;
    }

    public /* synthetic */ C0719a(AbstractC1644k abstractC1644k, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? MasterDatabase.INSTANCE.c().P() : abstractC1644k);
    }

    /* JADX INFO: renamed from: Hv.a$b, reason: from toString */
    /* JADX INFO: compiled from: CountBackupableMediaUseCase.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u0017\u0010\u0012R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00058\u0006¢\u0006\f\n\u0004\b \u0010\u001f\u001a\u0004\b\"\u0010!R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u0018\u001a\u0004\b\u001e\u0010\u001aR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b$\u0010\u001d¨\u0006%"}, d2 = {"LHv/a$b;", "", "", "chatIdLessThan", "startChatLogId", "", "offChatRoomIds", "", "batchSize", "mediaTypes", "expireDays", "overrideExpireAtMillis", "<init>", "(JLjava/lang/Long;Ljava/util/List;ILjava/util/List;JLjava/lang/Long;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "b", "()J", "Ljava/lang/Long;", "g", "()Ljava/lang/Long;", "c", "Ljava/util/List;", "e", "()Ljava/util/List;", "d", "I", "f", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Params {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final long chatIdLessThan;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final Long startChatLogId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final List<Long> offChatRoomIds;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final int batchSize;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final List<Integer> mediaTypes;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final long expireDays;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final Long overrideExpireAtMillis;

        public Params(long j, Long l, List<Long> list, int i, List<Integer> list2, long j2, Long l2) {
            Intrinsics.j(list, "offChatRoomIds");
            Intrinsics.j(list2, "mediaTypes");
            this.chatIdLessThan = j;
            this.startChatLogId = l;
            this.offChatRoomIds = list;
            this.batchSize = i;
            this.mediaTypes = list2;
            this.expireDays = j2;
            this.overrideExpireAtMillis = l2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getBatchSize() {
            return this.batchSize;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getChatIdLessThan() {
            return this.chatIdLessThan;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final long getExpireDays() {
            return this.expireDays;
        }

        public final List<Integer> d() {
            return this.mediaTypes;
        }

        public final List<Long> e() {
            return this.offChatRoomIds;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Params)) {
                return false;
            }
            Params params = (Params) other;
            return this.chatIdLessThan == params.chatIdLessThan && Intrinsics.e(this.startChatLogId, params.startChatLogId) && Intrinsics.e(this.offChatRoomIds, params.offChatRoomIds) && this.batchSize == params.batchSize && Intrinsics.e(this.mediaTypes, params.mediaTypes) && this.expireDays == params.expireDays && Intrinsics.e(this.overrideExpireAtMillis, params.overrideExpireAtMillis);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final Long getOverrideExpireAtMillis() {
            return this.overrideExpireAtMillis;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final Long getStartChatLogId() {
            return this.startChatLogId;
        }

        public int hashCode() {
            int iHashCode = Long.hashCode(this.chatIdLessThan) * 31;
            Long l = this.startChatLogId;
            int iHashCode2 = (((((((((iHashCode + (l == null ? 0 : l.hashCode())) * 31) + this.offChatRoomIds.hashCode()) * 31) + Integer.hashCode(this.batchSize)) * 31) + this.mediaTypes.hashCode()) * 31) + Long.hashCode(this.expireDays)) * 31;
            Long l2 = this.overrideExpireAtMillis;
            return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
        }

        public String toString() {
            return "Params(chatIdLessThan=" + this.chatIdLessThan + ", startChatLogId=" + this.startChatLogId + ", offChatRoomIds=" + this.offChatRoomIds + ", batchSize=" + this.batchSize + ", mediaTypes=" + this.mediaTypes + ", expireDays=" + this.expireDays + ", overrideExpireAtMillis=" + this.overrideExpireAtMillis + ")";
        }

        public /* synthetic */ Params(long j, Long l, List list, int i, List list2, long j2, Long l2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, (i2 & 2) != 0 ? null : l, (i2 & 4) != 0 ? CollectionsKt.emptyList() : list, (i2 & 8) != 0 ? 1000 : i, (i2 & 16) != 0 ? CollectionsKt.listOf(new Integer[]{Integer.valueOf(Op.c.Photo.getValue()), Integer.valueOf(Op.c.Video.getValue()), Integer.valueOf(Op.c.MultiPhoto.getValue()), Integer.valueOf(Op.c.Audio.getValue()), Integer.valueOf(Op.c.File.getValue())}) : list2, (i2 & 32) != 0 ? 14L : j2, (i2 & 64) != 0 ? null : l2);
        }
    }
}
