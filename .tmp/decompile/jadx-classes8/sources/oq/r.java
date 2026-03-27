package oq;

import eq.A1;
import eq.AbstractC1996l2;
import jq.LocoBody;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LocoPushJob.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b \u0018\u0000 \u000b*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\rB\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00068\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Loq/r;", "Leq/A1;", "T", "Llq/F;", "Ljq/k;", "request", "Lqq/e;", "setting", "<init>", "(Ljq/k;Lqq/e;)V", "Leq/l2;", "c", "(Ljq/k;)Leq/l2;", "a", "Ljq/k;", "b", "()Ljq/k;", "Lqq/e;", "getSetting", "()Lqq/e;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public abstract class r<T extends A1> implements lq.F<T> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final jq.k request;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final qq.e setting;

    /* JADX INFO: renamed from: oq.r$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LocoPushJob.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0086@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Loq/r$a;", "", "<init>", "()V", "Ljq/l;", "response", "Lfq/g;", "client", "Lqq/e;", "setting", "Luy0/h;", "Ljq/h;", "flowCollector", "", "a", "(Ljq/l;Lfq/g;Lqq/e;Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {

        /* JADX INFO: renamed from: oq.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LocoPushJob.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.core.loco.protocol.job.push.LocoPushJob$Companion", f = "LocoPushJob.kt", l = {61, 66}, m = "execute")
        public static final class C0451a extends ContinuationImpl {
            public Object C;
            public Object D;
            public /* synthetic */ Object E;
            public int G;

            public C0451a(Continuation<? super C0451a> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.E = obj;
                this.G |= Integer.MIN_VALUE;
                return Companion.this.a(null, null, null, null, this);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code restructure failed: missing block: B:36:0x0116, code lost:
        
            if (r0.emit(r2, r5) == r1) goto L37;
         */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00c7  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object a(jq.l r18, Kz0.g r19, qq.e r20, uy0.h<? super jq.h> r21, kotlin.coroutines.Continuation<? super kotlin.Unit> r22) {
            /*
                Method dump skipped, instruction units count: 284
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: oq.r.Companion.a(jq.l, fq.g, qq.e, uy0.h, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public Companion() {
        }
    }

    public r(jq.k kVar, qq.e eVar) {
        Intrinsics.j(kVar, "request");
        Intrinsics.j(eVar, "setting");
        this.request = kVar;
        this.setting = eVar;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final jq.k getRequest() {
        return this.request;
    }

    public AbstractC1996l2 c(jq.k request) {
        Integer num;
        Integer num2;
        String str;
        String str2;
        String str3;
        Intrinsics.j(request, "request");
        LocoBody body = request.getBody();
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj = body.getBson().get("status");
            dA0.g gVar = obj instanceof dA0.g ? (dA0.g) obj : null;
            num = (Integer) (gVar != null ? new LocoBody(gVar) : null);
        } else {
            Object obj2 = body.getBson().get("status");
            if (!(obj2 instanceof Integer)) {
                obj2 = null;
            }
            num = (Integer) obj2;
        }
        int iIntValue = num != null ? num.intValue() : jq.m.Undefined.getStatus();
        if (jq.m.INSTANCE.a(iIntValue) == jq.m.Success) {
            return AbstractC1996l2.b.b;
        }
        LocoBody body2 = request.getBody();
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj3 = body2.getBson().get("qt");
            dA0.g gVar2 = obj3 instanceof dA0.g ? (dA0.g) obj3 : null;
            num2 = (Integer) (gVar2 != null ? new LocoBody(gVar2) : null);
        } else {
            Object obj4 = body2.getBson().get("qt");
            if (!(obj4 instanceof Integer)) {
                obj4 = null;
            }
            num2 = (Integer) obj4;
        }
        Integer num3 = num2;
        LocoBody body3 = request.getBody();
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj5 = body3.getBson().get("errMsg");
            dA0.g gVar3 = obj5 instanceof dA0.g ? (dA0.g) obj5 : null;
            str = (String) (gVar3 != null ? new LocoBody(gVar3) : null);
        } else {
            Object obj6 = body3.getBson().get("errMsg");
            if (!(obj6 instanceof String)) {
                obj6 = null;
            }
            str = (String) obj6;
        }
        String str4 = str;
        LocoBody body4 = request.getBody();
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj7 = body4.getBson().get("errUrl");
            dA0.g gVar4 = obj7 instanceof dA0.g ? (dA0.g) obj7 : null;
            str2 = (String) (gVar4 != null ? new LocoBody(gVar4) : null);
        } else {
            Object obj8 = body4.getBson().get("errUrl");
            if (!(obj8 instanceof String)) {
                obj8 = null;
            }
            str2 = (String) obj8;
        }
        String str5 = str2;
        LocoBody body5 = request.getBody();
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj9 = body5.getBson().get("errUrlLabel");
            dA0.g gVar5 = obj9 instanceof dA0.g ? (dA0.g) obj9 : null;
            str3 = (String) (gVar5 != null ? new LocoBody(gVar5) : null);
        } else {
            Object obj10 = body5.getBson().get("errUrlLabel");
            str3 = (String) (obj10 instanceof String ? obj10 : null);
        }
        return new AbstractC1996l2.Error(iIntValue, num3, str4, str5, str3);
    }
}
