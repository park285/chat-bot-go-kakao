package er;

import Ry0.b;
import Ry0.k;
import com.kakao.talk.core.tracker.data.model.EventRequest;
import fr.S2EventEntity;
import fr.e;
import gr.C2537c;
import gr.TrackEvent;
import hr.C2745a;
import iy0.s;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.json.JSONObject;

/* JADX INFO: renamed from: er.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: S2EventRepository.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\nH\u0086@¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J$\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0082@¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00130\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\"R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00140#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010$R\u0014\u0010'\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010&R\u0014\u0010(\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\r\u0010&¨\u0006)"}, d2 = {"Ler/a;", "", "Lfr/e;", "localDataSource", "Lhr/a;", "remoteDataSource", "<init>", "(Lfr/e;Lhr/a;)V", "Lgr/e;", "trackEvent", "", "c", "(Lgr/e;)V", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "maxEventCount", "f", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lfr/d;", "eventEntities", "Lgr/d;", "d", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kakao/talk/core/tracker/data/model/EventRequest;", "g", "(Ljava/util/List;)Ljava/util/List;", "entity", "", "b", "(Lfr/d;)Z", "a", "Lfr/e;", "Lhr/a;", "Ljava/util/Queue;", "Ljava/util/Queue;", "eventQueue", "I", "MAX_S2_EVENTS_CHUNK_SIZE", "S2_EVENT_SUCCESS_STATUS", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C2042a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final e localDataSource;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final C2745a remoteDataSource;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Queue<S2EventEntity> eventQueue;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int MAX_S2_EVENTS_CHUNK_SIZE;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int S2_EVENT_SUCCESS_STATUS;

    /* JADX INFO: renamed from: er.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: S2EventRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.tracker.data.S2EventRepository", f = "S2EventRepository.kt", l = {102}, m = "makeS2EventDataList")
    public static final class C0356a extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public Object F;
        public /* synthetic */ Object G;
        public int I;

        public C0356a(Continuation<? super C0356a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.G = obj;
            this.I |= Integer.MIN_VALUE;
            return C2042a.this.d(null, this);
        }
    }

    /* JADX INFO: renamed from: er.a$b */
    /* JADX INFO: compiled from: S2EventRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.tracker.data.S2EventRepository", f = "S2EventRepository.kt", l = {64}, m = "saveToDb")
    public static final class b extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return C2042a.this.e(this);
        }
    }

    /* JADX INFO: renamed from: er.a$c */
    /* JADX INFO: compiled from: S2EventRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.tracker.data.S2EventRepository", f = "S2EventRepository.kt", l = {73, 74, 77, 81}, m = "sendS2Events")
    public static final class c extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public /* synthetic */ Object F;
        public int H;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.F = obj;
            this.H |= Integer.MIN_VALUE;
            return C2042a.this.f(0, this);
        }
    }

    public C2042a(e eVar, C2745a c2745a) {
        Intrinsics.j(eVar, "localDataSource");
        Intrinsics.j(c2745a, "remoteDataSource");
        this.localDataSource = eVar;
        this.remoteDataSource = c2745a;
        this.eventQueue = new LinkedBlockingQueue();
        this.MAX_S2_EVENTS_CHUNK_SIZE = 102400;
        this.S2_EVENT_SUCCESS_STATUS = 200;
    }

    public final boolean b(S2EventEntity entity) {
        long timestamp = entity.getTimestamp();
        String pageId = entity.getPageId();
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String str = String.format(Locale.US, "%02d", Arrays.copyOf(new Object[]{entity.getActionId()}, 1));
        Intrinsics.i(str, "format(...)");
        String metadata = entity.getMetadata();
        if (metadata == null) {
            metadata = new JSONObject().toString();
            Intrinsics.i(metadata, "toString(...)");
        }
        EventRequest eventRequestA = C2537c.a(timestamp, pageId, str, new JSONObject(metadata));
        b.a aVar = Ry0.b.d;
        aVar.a();
        return k.o(aVar.e(EventRequest.INSTANCE.serializer(), eventRequestA)).toString().length() <= this.MAX_S2_EVENTS_CHUNK_SIZE;
    }

    public final void c(TrackEvent trackEvent) {
        Intrinsics.j(trackEvent, "trackEvent");
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.i(localDateNow, "now(...)");
        String strC = p50.a.c(localDateNow, "yyyyMMdd");
        Map<String, String> mapB = trackEvent.b();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : mapB.entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        String string = new JSONObject(linkedHashMap).toString();
        Intrinsics.g(string);
        s.S(string, "'", "''", false, 4, (Object) null);
        Intrinsics.i(string, "apply(...)");
        S2EventEntity s2EventEntity = new S2EventEntity(null, strC, trackEvent.getPageId(), Integer.valueOf(trackEvent.getActionId()), string, trackEvent.getTimeStamp());
        if (b(s2EventEntity)) {
            this.eventQueue.add(s2EventEntity);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0070 A[Catch: all -> 0x003d, TryCatch #0 {all -> 0x003d, blocks: (B:12:0x0035, B:29:0x0087, B:30:0x009d, B:32:0x00a3, B:34:0x00af, B:35:0x00b3, B:24:0x006a, B:26:0x0070, B:36:0x00c1, B:23:0x005b), top: B:40:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a3 A[Catch: all -> 0x003d, TryCatch #0 {all -> 0x003d, blocks: (B:12:0x0035, B:29:0x0087, B:30:0x009d, B:32:0x00a3, B:34:0x00af, B:35:0x00b3, B:24:0x006a, B:26:0x0070, B:36:0x00c1, B:23:0x005b), top: B:40:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c1 A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #0 {all -> 0x003d, blocks: (B:12:0x0035, B:29:0x0087, B:30:0x009d, B:32:0x00a3, B:34:0x00af, B:35:0x00b3, B:24:0x006a, B:26:0x0070, B:36:0x00c1, B:23:0x005b), top: B:40:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0084 -> B:29:0x0087). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(java.util.List<fr.S2EventEntity> r10, kotlin.coroutines.Continuation<? super java.util.List<gr.S2EventData>> r11) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: er.C2042a.d(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof er.C2042a.b
            if (r0 == 0) goto L13
            r0 = r5
            er.a$b r0 = (er.C2042a.b) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            er.a$b r0 = new er.a$b
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r4 = r0.C
            er.a r4 = (er.C2042a) r4
            kotlin.ResultKt.b(r5)     // Catch: java.lang.Throwable -> L2d
            goto L4b
        L2d:
            r5 = move-exception
            goto L52
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.b(r5)
            kotlin.Result$Companion r5 = kotlin.Result.D     // Catch: java.lang.Throwable -> L2d
            fr.e r5 = r4.localDataSource     // Catch: java.lang.Throwable -> L2d
            java.util.Queue<fr.d> r2 = r4.eventQueue     // Catch: java.lang.Throwable -> L2d
            r0.C = r4     // Catch: java.lang.Throwable -> L2d
            r0.F = r3     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r5 = r5.c(r2, r0)     // Catch: java.lang.Throwable -> L2d
            if (r5 != r1) goto L4b
            return r1
        L4b:
            kotlin.Unit r5 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r5 = kotlin.Result.b(r5)     // Catch: java.lang.Throwable -> L2d
            goto L5c
        L52:
            kotlin.Result$Companion r0 = kotlin.Result.D
            java.lang.Object r5 = kotlin.ResultKt.a(r5)
            java.lang.Object r5 = kotlin.Result.b(r5)
        L5c:
            boolean r0 = kotlin.Result.h(r5)
            if (r0 == 0) goto L6a
            r0 = r5
            kotlin.Unit r0 = (kotlin.Unit) r0
            java.util.Queue<fr.d> r4 = r4.eventQueue
            r4.clear()
        L6a:
            kotlin.Result.e(r5)
            kotlin.Unit r4 = kotlin.Unit.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: er.C2042a.e(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0080, code lost:
    
        if (r10 == r1) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00c9 -> B:51:0x00f3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00ce -> B:51:0x00f3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00da -> B:51:0x00f3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x00f1 -> B:50:0x00f2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(int r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: er.C2042a.f(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final List<List<EventRequest>> g(List<S2EventEntity> eventEntities) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        for (S2EventEntity s2EventEntity : eventEntities) {
            long timestamp = s2EventEntity.getTimestamp();
            String pageId = s2EventEntity.getPageId();
            StringCompanionObject stringCompanionObject = StringCompanionObject.a;
            String str = String.format(Locale.US, "%02d", Arrays.copyOf(new Object[]{s2EventEntity.getActionId()}, 1));
            Intrinsics.i(str, "format(...)");
            String metadata = s2EventEntity.getMetadata();
            if (metadata == null) {
                metadata = new JSONObject().toString();
                Intrinsics.i(metadata, "toString(...)");
            }
            EventRequest eventRequestA = C2537c.a(timestamp, pageId, str, new JSONObject(metadata));
            b.a aVar = Ry0.b.d;
            aVar.a();
            int length = k.o(aVar.e(EventRequest.INSTANCE.serializer(), eventRequestA)).toString().length();
            int i2 = this.MAX_S2_EVENTS_CHUNK_SIZE;
            if (length <= i2) {
                if (i + length > i2) {
                    arrayList.add(arrayList2);
                    arrayList2.clear();
                    i = 0;
                }
                i += length;
                arrayList2.add(eventRequestA);
            }
        }
        if (!arrayList2.isEmpty()) {
            arrayList.add(arrayList2);
        }
        return arrayList;
    }
}
