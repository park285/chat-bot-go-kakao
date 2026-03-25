package uy0;

import c3.h;
import h3.f;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import uy0.i;

/* JADX INFO: renamed from: Tq.b, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: DebugPreferenceType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\u001a3\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a;\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\t\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a3\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00062\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\r0\u0003H\u0000¢\u0006\u0004\b\u000e\u0010\b\u001a;\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\n2\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\r0\u00032\u0006\u0010\t\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a3\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00062\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003H\u0000¢\u0006\u0004\b\u0012\u0010\b\u001a;\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\n2\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\u0006\u0010\t\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a3\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00150\u0003H\u0000¢\u0006\u0004\b\u0016\u0010\b¨\u0006\u0017"}, d2 = {"Lc3/h;", "Lh3/f;", "dataStore", "Lh3/f$a;", "", "key", "LZ40/b;", "b", "(Lc3/h;Lh3/f$a;)LZ40/b;", "defaultValue", "LZ40/a;", "a", "(Lc3/h;Lh3/f$a;Z)LZ40/a;", "", "g", "f", "(Lc3/h;Lh3/f$a;Ljava/lang/String;)LZ40/a;", "", "d", "c", "(Lc3/h;Lh3/f$a;I)LZ40/a;", "", "e", "core_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C1060b {

    /* JADX INFO: renamed from: Tq.b$a */
    /* JADX INFO: compiled from: DebugPreferenceType.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\tH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Tq/b$a", "LZ40/b;", "", "value", "", "a", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luy0/g;", "invoke", "()Luy0/g;", "Lh3/f$a;", "Lh3/f$a;", "getKey", "()Lh3/f$a;", "key", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a implements Z40.b<Boolean> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final f.a<Boolean> key;
        public final /* synthetic */ f.a<Boolean> b;
        public final /* synthetic */ h<h3.f> c;

        /* JADX INFO: renamed from: Tq.b$a$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: DebugPreferenceType.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Luy0/h;", "", "", "<anonymous>", "(Luy0/h;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.preferences.debug.DebugPreferenceTypeKt$debugBooleanPreference$1$invoke$2", f = "DebugPreferenceType.kt", l = {41}, m = "invokeSuspend")
        public static final class C0167a extends SuspendLambda implements Function2<h<? super Boolean>, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;

            public C0167a(Continuation<? super C0167a> continuation) {
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0167a c0167a = new C0167a(continuation);
                c0167a.D = obj;
                return c0167a;
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    h hVar = (h) this.D;
                    this.C = 1;
                    if (hVar.emit((Object) null, this) == objF) {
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

            public final Object invoke(h<? super Boolean> hVar, Continuation<? super Unit> continuation) {
                return create(hVar, continuation).invokeSuspend(Unit.a);
            }
        }

        public a(f.a<Boolean> aVar, h<h3.f> hVar) {
            this.b = aVar;
            this.c = hVar;
            this.key = aVar;
        }

        public Object a(boolean z, Continuation<? super Unit> continuation) {
            return Unit.a;
        }

        public Object b(Continuation<? super Unit> continuation) {
            return Unit.a;
        }

        public f.a<Boolean> getKey() {
            return this.key;
        }

        public uy0.g<Boolean> invoke() {
            return i.R(new C0167a(null));
        }

        public /* bridge */ /* synthetic */ Object set(Object obj, Continuation continuation) {
            return a(((Boolean) obj).booleanValue(), continuation);
        }
    }

    /* JADX INFO: renamed from: Tq.b$b */
    /* JADX INFO: compiled from: DebugPreferenceType.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Tq/b$b", "LZ40/a;", "", "value", "", "d", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luy0/g;", "invoke", "()Luy0/g;", "Lh3/f$a;", "a", "Lh3/f$a;", "getKey", "()Lh3/f$a;", "key", "Z", "c", "()Ljava/lang/Boolean;", "defaultValue", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b implements Z40.a<Boolean> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final f.a<Boolean> key;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final boolean defaultValue;
        public final /* synthetic */ f.a<Boolean> c;
        public final /* synthetic */ boolean d;
        public final /* synthetic */ h<h3.f> e;

        /* JADX INFO: renamed from: Tq.b$b$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: DebugPreferenceType.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Luy0/h;", "", "", "<anonymous>", "(Luy0/h;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.preferences.debug.DebugPreferenceTypeKt$debugBooleanPreference$2$invoke$2", f = "DebugPreferenceType.kt", l = {74}, m = "invokeSuspend")
        public static final class C0168a extends SuspendLambda implements Function2<h<? super Boolean>, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public final /* synthetic */ boolean E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0168a(boolean z, Continuation<? super C0168a> continuation) {
                super(2, continuation);
                this.E = z;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0168a c0168a = new C0168a(this.E, continuation);
                c0168a.D = obj;
                return c0168a;
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    h hVar = (h) this.D;
                    Boolean boolA = Boxing.a(this.E);
                    this.C = 1;
                    if (hVar.emit(boolA, this) == objF) {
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

            public final Object invoke(h<? super Boolean> hVar, Continuation<? super Unit> continuation) {
                return create(hVar, continuation).invokeSuspend(Unit.a);
            }
        }

        public b(f.a<Boolean> aVar, boolean z, h<h3.f> hVar) {
            this.c = aVar;
            this.d = z;
            this.e = hVar;
            this.key = aVar;
            this.defaultValue = z;
        }

        public Object b(Continuation<? super Unit> continuation) {
            return Unit.a;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Boolean a() {
            return Boolean.valueOf(this.defaultValue);
        }

        public Object d(boolean z, Continuation<? super Unit> continuation) {
            return Unit.a;
        }

        public f.a<Boolean> getKey() {
            return this.key;
        }

        public uy0.g<Boolean> invoke() {
            return i.R(new C0168a(this.d, null));
        }

        public /* bridge */ /* synthetic */ Object set(Object obj, Continuation continuation) {
            return d(((Boolean) obj).booleanValue(), continuation);
        }
    }

    /* JADX INFO: renamed from: Tq.b$c */
    /* JADX INFO: compiled from: DebugPreferenceType.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\tH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Tq/b$c", "LZ40/b;", "", "value", "", "a", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luy0/g;", "invoke", "()Luy0/g;", "Lh3/f$a;", "Lh3/f$a;", "getKey", "()Lh3/f$a;", "key", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class c implements Z40.b<Integer> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final f.a<Integer> key;
        public final /* synthetic */ f.a<Integer> b;
        public final /* synthetic */ h<h3.f> c;

        /* JADX INFO: renamed from: Tq.b$c$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: DebugPreferenceType.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Luy0/h;", "", "", "<anonymous>", "(Luy0/h;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.preferences.debug.DebugPreferenceTypeKt$debugIntPreference$1$invoke$2", f = "DebugPreferenceType.kt", l = {169}, m = "invokeSuspend")
        public static final class C0169a extends SuspendLambda implements Function2<h<? super Integer>, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;

            public C0169a(Continuation<? super C0169a> continuation) {
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0169a c0169a = new C0169a(continuation);
                c0169a.D = obj;
                return c0169a;
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    h hVar = (h) this.D;
                    this.C = 1;
                    if (hVar.emit((Object) null, this) == objF) {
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

            public final Object invoke(h<? super Integer> hVar, Continuation<? super Unit> continuation) {
                return create(hVar, continuation).invokeSuspend(Unit.a);
            }
        }

        public c(f.a<Integer> aVar, h<h3.f> hVar) {
            this.b = aVar;
            this.c = hVar;
            this.key = aVar;
        }

        public Object a(int i, Continuation<? super Unit> continuation) {
            return Unit.a;
        }

        public Object b(Continuation<? super Unit> continuation) {
            return Unit.a;
        }

        public f.a<Integer> getKey() {
            return this.key;
        }

        public uy0.g<Integer> invoke() {
            return i.R(new C0169a(null));
        }

        public /* bridge */ /* synthetic */ Object set(Object obj, Continuation continuation) {
            return a(((Number) obj).intValue(), continuation);
        }
    }

    /* JADX INFO: renamed from: Tq.b$d */
    /* JADX INFO: compiled from: DebugPreferenceType.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Tq/b$d", "LZ40/a;", "", "value", "", "d", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luy0/g;", "invoke", "()Luy0/g;", "Lh3/f$a;", "a", "Lh3/f$a;", "getKey", "()Lh3/f$a;", "key", "I", "c", "()Ljava/lang/Integer;", "defaultValue", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class d implements Z40.a<Integer> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final f.a<Integer> key;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final int defaultValue;
        public final /* synthetic */ f.a<Integer> c;
        public final /* synthetic */ int d;
        public final /* synthetic */ h<h3.f> e;

        /* JADX INFO: renamed from: Tq.b$d$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: DebugPreferenceType.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Luy0/h;", "", "", "<anonymous>", "(Luy0/h;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.preferences.debug.DebugPreferenceTypeKt$debugIntPreference$2$invoke$2", f = "DebugPreferenceType.kt", l = {202}, m = "invokeSuspend")
        public static final class C0170a extends SuspendLambda implements Function2<h<? super Integer>, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public final /* synthetic */ int E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0170a(int i, Continuation<? super C0170a> continuation) {
                super(2, continuation);
                this.E = i;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0170a c0170a = new C0170a(this.E, continuation);
                c0170a.D = obj;
                return c0170a;
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    h hVar = (h) this.D;
                    Integer numD = Boxing.d(this.E);
                    this.C = 1;
                    if (hVar.emit(numD, this) == objF) {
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

            public final Object invoke(h<? super Integer> hVar, Continuation<? super Unit> continuation) {
                return create(hVar, continuation).invokeSuspend(Unit.a);
            }
        }

        public d(f.a<Integer> aVar, int i, h<h3.f> hVar) {
            this.c = aVar;
            this.d = i;
            this.e = hVar;
            this.key = aVar;
            this.defaultValue = i;
        }

        public Object b(Continuation<? super Unit> continuation) {
            return Unit.a;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Integer a() {
            return Integer.valueOf(this.defaultValue);
        }

        public Object d(int i, Continuation<? super Unit> continuation) {
            return Unit.a;
        }

        public f.a<Integer> getKey() {
            return this.key;
        }

        public uy0.g<Integer> invoke() {
            return i.R(new C0170a(this.d, null));
        }

        public /* bridge */ /* synthetic */ Object set(Object obj, Continuation continuation) {
            return d(((Number) obj).intValue(), continuation);
        }
    }

    /* JADX INFO: renamed from: Tq.b$e */
    /* JADX INFO: compiled from: DebugPreferenceType.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\tH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Tq/b$e", "LZ40/b;", "", "value", "", "a", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luy0/g;", "invoke", "()Luy0/g;", "Lh3/f$a;", "Lh3/f$a;", "getKey", "()Lh3/f$a;", "key", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class e implements Z40.b<Long> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final f.a<Long> key;
        public final /* synthetic */ f.a<Long> b;
        public final /* synthetic */ h<h3.f> c;

        /* JADX INFO: renamed from: Tq.b$e$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: DebugPreferenceType.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Luy0/h;", "", "", "<anonymous>", "(Luy0/h;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.preferences.debug.DebugPreferenceTypeKt$debugLongPreference$1$invoke$2", f = "DebugPreferenceType.kt", l = {233}, m = "invokeSuspend")
        public static final class C0171a extends SuspendLambda implements Function2<h<? super Long>, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;

            public C0171a(Continuation<? super C0171a> continuation) {
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0171a c0171a = new C0171a(continuation);
                c0171a.D = obj;
                return c0171a;
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    h hVar = (h) this.D;
                    this.C = 1;
                    if (hVar.emit((Object) null, this) == objF) {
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

            public final Object invoke(h<? super Long> hVar, Continuation<? super Unit> continuation) {
                return create(hVar, continuation).invokeSuspend(Unit.a);
            }
        }

        public e(f.a<Long> aVar, h<h3.f> hVar) {
            this.b = aVar;
            this.c = hVar;
            this.key = aVar;
        }

        public Object a(long j, Continuation<? super Unit> continuation) {
            return Unit.a;
        }

        public Object b(Continuation<? super Unit> continuation) {
            return Unit.a;
        }

        public f.a<Long> getKey() {
            return this.key;
        }

        public uy0.g<Long> invoke() {
            return i.R(new C0171a(null));
        }

        public /* bridge */ /* synthetic */ Object set(Object obj, Continuation continuation) {
            return a(((Number) obj).longValue(), continuation);
        }
    }

    /* JADX INFO: renamed from: Tq.b$f */
    /* JADX INFO: compiled from: DebugPreferenceType.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\tH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Tq/b$f", "LZ40/b;", "", "value", "", "a", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luy0/g;", "invoke", "()Luy0/g;", "Lh3/f$a;", "Lh3/f$a;", "getKey", "()Lh3/f$a;", "key", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class f implements Z40.b<String> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final f.a<String> key;
        public final /* synthetic */ f.a<String> b;
        public final /* synthetic */ h<h3.f> c;

        /* JADX INFO: renamed from: Tq.b$f$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: DebugPreferenceType.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Luy0/h;", "", "", "<anonymous>", "(Luy0/h;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.preferences.debug.DebugPreferenceTypeKt$debugStringPreference$1$invoke$2", f = "DebugPreferenceType.kt", l = {105}, m = "invokeSuspend")
        public static final class C0172a extends SuspendLambda implements Function2<h<? super String>, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;

            public C0172a(Continuation<? super C0172a> continuation) {
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0172a c0172a = new C0172a(continuation);
                c0172a.D = obj;
                return c0172a;
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    h hVar = (h) this.D;
                    this.C = 1;
                    if (hVar.emit((Object) null, this) == objF) {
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

            public final Object invoke(h<? super String> hVar, Continuation<? super Unit> continuation) {
                return create(hVar, continuation).invokeSuspend(Unit.a);
            }
        }

        public f(f.a<String> aVar, h<h3.f> hVar) {
            this.b = aVar;
            this.c = hVar;
            this.key = aVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object set(String str, Continuation<? super Unit> continuation) {
            return Unit.a;
        }

        public Object b(Continuation<? super Unit> continuation) {
            return Unit.a;
        }

        public f.a<String> getKey() {
            return this.key;
        }

        public uy0.g<String> invoke() {
            return i.R(new C0172a(null));
        }
    }

    /* JADX INFO: renamed from: Tq.b$g */
    /* JADX INFO: compiled from: DebugPreferenceType.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Tq/b$g", "LZ40/a;", "", "value", "", "d", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luy0/g;", "invoke", "()Luy0/g;", "Lh3/f$a;", "a", "Lh3/f$a;", "getKey", "()Lh3/f$a;", "key", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "defaultValue", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class g implements Z40.a<String> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final f.a<String> key;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String defaultValue;
        public final /* synthetic */ f.a<String> c;
        public final /* synthetic */ String d;
        public final /* synthetic */ h<h3.f> e;

        /* JADX INFO: renamed from: Tq.b$g$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: DebugPreferenceType.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Luy0/h;", "", "", "<anonymous>", "(Luy0/h;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.preferences.debug.DebugPreferenceTypeKt$debugStringPreference$2$invoke$2", f = "DebugPreferenceType.kt", l = {138}, m = "invokeSuspend")
        public static final class C0173a extends SuspendLambda implements Function2<h<? super String>, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public final /* synthetic */ String E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0173a(String str, Continuation<? super C0173a> continuation) {
                super(2, continuation);
                this.E = str;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0173a c0173a = new C0173a(this.E, continuation);
                c0173a.D = obj;
                return c0173a;
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    h hVar = (h) this.D;
                    String str = this.E;
                    this.C = 1;
                    if (hVar.emit(str, this) == objF) {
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

            public final Object invoke(h<? super String> hVar, Continuation<? super Unit> continuation) {
                return create(hVar, continuation).invokeSuspend(Unit.a);
            }
        }

        public g(f.a<String> aVar, String str, h<h3.f> hVar) {
            this.c = aVar;
            this.d = str;
            this.e = hVar;
            this.key = aVar;
            this.defaultValue = str;
        }

        public Object b(Continuation<? super Unit> continuation) {
            return Unit.a;
        }

        /* JADX INFO: renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public String a() {
            return this.defaultValue;
        }

        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Object set(String str, Continuation<? super Unit> continuation) {
            return Unit.a;
        }

        public f.a<String> getKey() {
            return this.key;
        }

        public uy0.g<String> invoke() {
            return i.R(new C0173a(this.d, null));
        }
    }

    public static final Z40.a<Boolean> a(h<h3.f> hVar, f.a<Boolean> aVar, boolean z) {
        Intrinsics.j(aVar, "key");
        return new b(aVar, z, hVar);
    }

    public static final Z40.b<Boolean> b(h<h3.f> hVar, f.a<Boolean> aVar) {
        Intrinsics.j(aVar, "key");
        return new a(aVar, hVar);
    }

    public static final Z40.a<Integer> c(h<h3.f> hVar, f.a<Integer> aVar, int i) {
        Intrinsics.j(aVar, "key");
        return new d(aVar, i, hVar);
    }

    public static final Z40.b<Integer> d(h<h3.f> hVar, f.a<Integer> aVar) {
        Intrinsics.j(aVar, "key");
        return new c(aVar, hVar);
    }

    public static final Z40.b<Long> e(h<h3.f> hVar, f.a<Long> aVar) {
        Intrinsics.j(aVar, "key");
        return new e(aVar, hVar);
    }

    public static final Z40.a<String> f(h<h3.f> hVar, f.a<String> aVar, String str) {
        Intrinsics.j(aVar, "key");
        Intrinsics.j(str, "defaultValue");
        return new g(aVar, str, hVar);
    }

    public static final Z40.b<String> g(h<h3.f> hVar, f.a<String> aVar) {
        Intrinsics.j(aVar, "key");
        return new f(aVar, hVar);
    }
}
