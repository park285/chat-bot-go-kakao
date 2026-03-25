package ry0;

import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import rx0.a;
import ry0.i;

/* JADX INFO: renamed from: k90.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PayAccountPreferenceStorageV2Bridge.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ$\u0010\f\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00022\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ,\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u00022\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\u000e\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lk90/e;", "Lkotlin/properties/ReadWriteProperty;", "", "", "Lk90/d;", "storageV2", "key", "<init>", "(Lk90/d;Ljava/lang/String;)V", "thisRef", "Lkotlin/reflect/KProperty;", "property", "c", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/String;", "value", "", "d", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;Ljava/lang/String;)V", "a", "Lk90/d;", "b", "Ljava/lang/String;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2883e implements ReadWriteProperty<Object, String> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC2882d storageV2;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String key;

    /* JADX INFO: renamed from: k90.e$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: PayAccountPreferenceStorageV2Bridge.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.storage.PayAccountPreferenceStorageV2Bridge$getValue$1", f = "PayAccountPreferenceStorageV2Bridge.kt", l = {LocoGetConf.TrailerInfo.CONTENT_EXPIRE_TIME_FIELD_NUMBER}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super String>, Object> {
        public int C;

        public M(Continuation<? super M> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2883e.this.new M(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                return obj;
            }
            ResultKt.b(obj);
            InterfaceC2882d interfaceC2882d = C2883e.this.storageV2;
            String str = C2883e.this.key;
            this.C = 1;
            Object objO = interfaceC2882d.o(str, this);
            return objO == objF ? objF : objO;
        }

        public final Object invoke(ry0.M m, Continuation<? super String> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: k90.e$b, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: PayAccountPreferenceStorageV2Bridge.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.storage.PayAccountPreferenceStorageV2Bridge$setValue$1", f = "PayAccountPreferenceStorageV2Bridge.kt", l = {20}, m = "invokeSuspend")
    public static final class C2884b extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ String E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2884b(String str, Continuation<? super C2884b> continuation) {
            super(2, continuation);
            this.E = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2883e.this.new C2884b(this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                InterfaceC2882d interfaceC2882d = C2883e.this.storageV2;
                String str = C2883e.this.key;
                String str2 = this.E;
                this.C = 1;
                if (interfaceC2882d.h(str, str2, this) == objF) {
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

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    public C2883e(InterfaceC2882d interfaceC2882d, String str) {
        Intrinsics.j(interfaceC2882d, "storageV2");
        Intrinsics.j(str, "key");
        this.storageV2 = interfaceC2882d;
        this.key = str;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String getValue(Object thisRef, KProperty<?> property) {
        Intrinsics.j(thisRef, "thisRef");
        Intrinsics.j(property, "property");
        return (String) i.f((CoroutineContext) null, new M(null), 1, (Object) null);
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void setValue(Object thisRef, KProperty<?> property, String value) {
        Intrinsics.j(thisRef, "thisRef");
        Intrinsics.j(property, "property");
        Intrinsics.j(value, "value");
        i.f((CoroutineContext) null, new C2884b(value, null), 1, (Object) null);
    }
}
