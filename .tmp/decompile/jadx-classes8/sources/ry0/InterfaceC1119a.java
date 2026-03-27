package ry0;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import rx0.a;
import ry0.i;

/* JADX INFO: renamed from: Vp.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Available1.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001f\bf\u0018\u00002\u00020\u0001:\u0001\u001dJ\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H¦@¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0007H¦@¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0007H¦@¢\u0006\u0004\b\u000b\u0010\tJ\u0010\u0010\f\u001a\u00020\u0007H¦@¢\u0006\u0004\b\f\u0010\tJ\u0010\u0010\r\u001a\u00020\u0007H¦@¢\u0006\u0004\b\r\u0010\tJ\u0010\u0010\u000e\u001a\u00020\u0007H¦@¢\u0006\u0004\b\u000e\u0010\tJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\u00020\u00078VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0019\u001a\u00020\u00078VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0017\u0010\u0013R\u001a\u0010\u001c\u001a\u00020\u00078VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001a\u0010\u0013R\u001a\u0010\u001f\u001a\u00020\u00078VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001d\u0010\u0013R\u001a\u0010\"\u001a\u00020\u00078VX\u0097\u0004¢\u0006\f\u0012\u0004\b!\u0010\u0015\u001a\u0004\b \u0010\u0013R\u001a\u0010%\u001a\u00020\u00078VX\u0097\u0004¢\u0006\f\u0012\u0004\b$\u0010\u0015\u001a\u0004\b#\u0010\u0013¨\u0006&"}, d2 = {"LVp/a;", "", "", "value", "", "d", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "l", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "h", "g", "j", "n", "available", "f", "(I)Z", "i", "()Z", "isAutoResendableWithBlocking$annotations", "()V", "isAutoResendableWithBlocking", "a", "isSyncContactToPCEnabledWithBlocking$annotations", "isSyncContactToPCEnabledWithBlocking", "e", "isLocationEnabledWithBlocking$annotations", "isLocationEnabledWithBlocking", "b", "isPCSettingsEnabledWithBlocking$annotations", "isPCSettingsEnabledWithBlocking", "c", "isMyWalletEnabledWithBlocking$annotations", "isMyWalletEnabledWithBlocking", "m", "isGroupCallEnabledWithBlocking$annotations", "isGroupCallEnabledWithBlocking", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC1119a {

    /* JADX INFO: renamed from: Vp.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Available1.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C0180a {

        /* JADX INFO: renamed from: Vp.a$a$a, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: Available1.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Z"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.flag.Available1$isAutoResendableWithBlocking$1", f = "Available1.kt", l = {37}, m = "invokeSuspend")
        public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Boolean>, Object> {
            public int C;
            public final /* synthetic */ InterfaceC1119a D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public M(InterfaceC1119a interfaceC1119a, Continuation<? super M> continuation) {
                super(2, continuation);
                this.D = interfaceC1119a;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new M(this.D, continuation);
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
                InterfaceC1119a interfaceC1119a = this.D;
                this.C = 1;
                Object objL = interfaceC1119a.l(this);
                return objL == objF ? objF : objL;
            }

            public final Object invoke(ry0.M m, Continuation<? super Boolean> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: Vp.a$a$b, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: Available1.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Z"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.flag.Available1$isGroupCallEnabledWithBlocking$1", f = "Available1.kt", l = {70}, m = "invokeSuspend")
        public static final class C1120b extends SuspendLambda implements Function2<ry0.M, Continuation<? super Boolean>, Object> {
            public int C;
            public final /* synthetic */ InterfaceC1119a D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1120b(InterfaceC1119a interfaceC1119a, Continuation<? super C1120b> continuation) {
                super(2, continuation);
                this.D = interfaceC1119a;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1120b(this.D, continuation);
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
                InterfaceC1119a interfaceC1119a = this.D;
                this.C = 1;
                Object objN = interfaceC1119a.n(this);
                return objN == objF ? objF : objN;
            }

            public final Object invoke(ry0.M m, Continuation<? super Boolean> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: Vp.a$a$c, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: Available1.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Z"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.flag.Available1$isLocationEnabledWithBlocking$1", f = "Available1.kt", l = {49}, m = "invokeSuspend")
        public static final class C1121c extends SuspendLambda implements Function2<ry0.M, Continuation<? super Boolean>, Object> {
            public int C;
            public final /* synthetic */ InterfaceC1119a D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1121c(InterfaceC1119a interfaceC1119a, Continuation<? super C1121c> continuation) {
                super(2, continuation);
                this.D = interfaceC1119a;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1121c(this.D, continuation);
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
                InterfaceC1119a interfaceC1119a = this.D;
                this.C = 1;
                Object objH = interfaceC1119a.h(this);
                return objH == objF ? objF : objH;
            }

            public final Object invoke(ry0.M m, Continuation<? super Boolean> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: Vp.a$a$d, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: Available1.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Z"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.flag.Available1$isMyWalletEnabledWithBlocking$1", f = "Available1.kt", l = {61}, m = "invokeSuspend")
        public static final class C1122d extends SuspendLambda implements Function2<ry0.M, Continuation<? super Boolean>, Object> {
            public int C;
            public final /* synthetic */ InterfaceC1119a D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1122d(InterfaceC1119a interfaceC1119a, Continuation<? super C1122d> continuation) {
                super(2, continuation);
                this.D = interfaceC1119a;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1122d(this.D, continuation);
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
                InterfaceC1119a interfaceC1119a = this.D;
                this.C = 1;
                Object objJ = interfaceC1119a.j(this);
                return objJ == objF ? objF : objJ;
            }

            public final Object invoke(ry0.M m, Continuation<? super Boolean> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: Vp.a$a$e, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: Available1.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Z"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.flag.Available1$isPCSettingsEnabledWithBlocking$1", f = "Available1.kt", l = {55}, m = "invokeSuspend")
        public static final class C1123e extends SuspendLambda implements Function2<ry0.M, Continuation<? super Boolean>, Object> {
            public int C;
            public final /* synthetic */ InterfaceC1119a D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1123e(InterfaceC1119a interfaceC1119a, Continuation<? super C1123e> continuation) {
                super(2, continuation);
                this.D = interfaceC1119a;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1123e(this.D, continuation);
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
                InterfaceC1119a interfaceC1119a = this.D;
                this.C = 1;
                Object objG = interfaceC1119a.g(this);
                return objG == objF ? objF : objG;
            }

            public final Object invoke(ry0.M m, Continuation<? super Boolean> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: Vp.a$a$f, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: Available1.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Z"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.flag.Available1$isSyncContactToPCEnabledWithBlocking$1", f = "Available1.kt", l = {43}, m = "invokeSuspend")
        public static final class C1124f extends SuspendLambda implements Function2<ry0.M, Continuation<? super Boolean>, Object> {
            public int C;
            public final /* synthetic */ InterfaceC1119a D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1124f(InterfaceC1119a interfaceC1119a, Continuation<? super C1124f> continuation) {
                super(2, continuation);
                this.D = interfaceC1119a;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1124f(this.D, continuation);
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
                InterfaceC1119a interfaceC1119a = this.D;
                this.C = 1;
                Object objK = interfaceC1119a.k(this);
                return objK == objF ? objF : objK;
            }

            public final Object invoke(ry0.M m, Continuation<? super Boolean> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        public static boolean a(InterfaceC1119a interfaceC1119a) {
            return ((Boolean) i.f((CoroutineContext) null, new M(interfaceC1119a, null), 1, (Object) null)).booleanValue();
        }

        public static boolean b(InterfaceC1119a interfaceC1119a) {
            return ((Boolean) i.f((CoroutineContext) null, new C1120b(interfaceC1119a, null), 1, (Object) null)).booleanValue();
        }

        public static boolean c(InterfaceC1119a interfaceC1119a) {
            return ((Boolean) i.f((CoroutineContext) null, new C1121c(interfaceC1119a, null), 1, (Object) null)).booleanValue();
        }

        public static boolean d(InterfaceC1119a interfaceC1119a) {
            return ((Boolean) i.f((CoroutineContext) null, new C1122d(interfaceC1119a, null), 1, (Object) null)).booleanValue();
        }

        public static boolean e(InterfaceC1119a interfaceC1119a) {
            return ((Boolean) i.f((CoroutineContext) null, new C1123e(interfaceC1119a, null), 1, (Object) null)).booleanValue();
        }

        public static boolean f(InterfaceC1119a interfaceC1119a) {
            return ((Boolean) i.f((CoroutineContext) null, new C1124f(interfaceC1119a, null), 1, (Object) null)).booleanValue();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Vp.a$b */
    /* JADX INFO: compiled from: Available1.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b \b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!¨\u0006\""}, d2 = {"LVp/a$b;", "", "", "maskingBit", "<init>", "(Ljava/lang/String;II)V", "mask", "I", "getMask", "()I", "STORY_AVAILABLE_MASK", "PLUS_FRIEND_WEB_LIST_AVAILABLE_MASK", "SET_CHAT_NAME_AVAILABLE_MASK", "FAVORITE_FRIENDS_AVAILABLE_MASK", "VOICETALK_SETTINGS_AVAILABLE_MASK", "MY_WALLET_AVAILABLE_MASK", "USE_BLOCKING_CONNECTION", "USE_LOCO_SECURE_LAYER", "VOIP_RECEIVE_MASK", "PC_SETTINGS_AVAILABLE_MASK", "GROUPCALL_AVAILABLE_MASK", "EMBEDDED_STICKER_AVAILABLE_MASK", "POOR_NETWORK_COUNTRY", "AUTO_RESENDABLE", "VOTE_AVAILABLE_MASK", "INVITE_FRIEND_BY_LINE_APP", "FIND_FRIEND_BY_SHAKE", "PERFORMANCE_CHECK_MASK", "PROMOTER_UI_AVAILABLE_MASK", "TRANSLATE_AVAILABLE_MASK", "SYNC_CONTACT_TO_PC_MASK", "LOCATION_ENABLED_MASK", "KAKAO_GROUP_MENU_AVAILABLE_MASK", "DNS_CACHE_AVAILABLE_MASK", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        private final int mask;

        @Deprecated
        public static final b STORY_AVAILABLE_MASK = new b("STORY_AVAILABLE_MASK", 0, 7);

        @Deprecated
        public static final b PLUS_FRIEND_WEB_LIST_AVAILABLE_MASK = new b("PLUS_FRIEND_WEB_LIST_AVAILABLE_MASK", 1, 8);

        @Deprecated
        public static final b SET_CHAT_NAME_AVAILABLE_MASK = new b("SET_CHAT_NAME_AVAILABLE_MASK", 2, 9);

        @Deprecated
        public static final b FAVORITE_FRIENDS_AVAILABLE_MASK = new b("FAVORITE_FRIENDS_AVAILABLE_MASK", 3, 10);

        @Deprecated
        public static final b VOICETALK_SETTINGS_AVAILABLE_MASK = new b("VOICETALK_SETTINGS_AVAILABLE_MASK", 4, 11);
        public static final b MY_WALLET_AVAILABLE_MASK = new b("MY_WALLET_AVAILABLE_MASK", 5, 13);
        public static final b USE_BLOCKING_CONNECTION = new b("USE_BLOCKING_CONNECTION", 6, 14);

        @Deprecated
        public static final b USE_LOCO_SECURE_LAYER = new b("USE_LOCO_SECURE_LAYER", 7, 15);
        public static final b VOIP_RECEIVE_MASK = new b("VOIP_RECEIVE_MASK", 8, 16);
        public static final b PC_SETTINGS_AVAILABLE_MASK = new b("PC_SETTINGS_AVAILABLE_MASK", 9, 17);
        public static final b GROUPCALL_AVAILABLE_MASK = new b("GROUPCALL_AVAILABLE_MASK", 10, 18);

        @Deprecated
        public static final b EMBEDDED_STICKER_AVAILABLE_MASK = new b("EMBEDDED_STICKER_AVAILABLE_MASK", 11, 19);

        @Deprecated
        public static final b POOR_NETWORK_COUNTRY = new b("POOR_NETWORK_COUNTRY", 12, 20);
        public static final b AUTO_RESENDABLE = new b("AUTO_RESENDABLE", 13, 21);

        @Deprecated
        public static final b VOTE_AVAILABLE_MASK = new b("VOTE_AVAILABLE_MASK", 14, 22);

        @Deprecated
        public static final b INVITE_FRIEND_BY_LINE_APP = new b("INVITE_FRIEND_BY_LINE_APP", 15, 23);

        @Deprecated
        public static final b FIND_FRIEND_BY_SHAKE = new b("FIND_FRIEND_BY_SHAKE", 16, 24);

        @Deprecated
        public static final b PERFORMANCE_CHECK_MASK = new b("PERFORMANCE_CHECK_MASK", 17, 25);

        @Deprecated
        public static final b PROMOTER_UI_AVAILABLE_MASK = new b("PROMOTER_UI_AVAILABLE_MASK", 18, 26);

        @Deprecated
        public static final b TRANSLATE_AVAILABLE_MASK = new b("TRANSLATE_AVAILABLE_MASK", 19, 27);
        public static final b SYNC_CONTACT_TO_PC_MASK = new b("SYNC_CONTACT_TO_PC_MASK", 20, 28);
        public static final b LOCATION_ENABLED_MASK = new b("LOCATION_ENABLED_MASK", 21, 29);

        @Deprecated
        public static final b KAKAO_GROUP_MENU_AVAILABLE_MASK = new b("KAKAO_GROUP_MENU_AVAILABLE_MASK", 22, 30);

        @Deprecated
        public static final b DNS_CACHE_AVAILABLE_MASK = new b("DNS_CACHE_AVAILABLE_MASK", 23, 31);

        private static final /* synthetic */ b[] $values() {
            return new b[]{STORY_AVAILABLE_MASK, PLUS_FRIEND_WEB_LIST_AVAILABLE_MASK, SET_CHAT_NAME_AVAILABLE_MASK, FAVORITE_FRIENDS_AVAILABLE_MASK, VOICETALK_SETTINGS_AVAILABLE_MASK, MY_WALLET_AVAILABLE_MASK, USE_BLOCKING_CONNECTION, USE_LOCO_SECURE_LAYER, VOIP_RECEIVE_MASK, PC_SETTINGS_AVAILABLE_MASK, GROUPCALL_AVAILABLE_MASK, EMBEDDED_STICKER_AVAILABLE_MASK, POOR_NETWORK_COUNTRY, AUTO_RESENDABLE, VOTE_AVAILABLE_MASK, INVITE_FRIEND_BY_LINE_APP, FIND_FRIEND_BY_SHAKE, PERFORMANCE_CHECK_MASK, PROMOTER_UI_AVAILABLE_MASK, TRANSLATE_AVAILABLE_MASK, SYNC_CONTACT_TO_PC_MASK, LOCATION_ENABLED_MASK, KAKAO_GROUP_MENU_AVAILABLE_MASK, DNS_CACHE_AVAILABLE_MASK};
        }

        static {
            b[] bVarArr$values = $values();
            $VALUES = bVarArr$values;
            $ENTRIES = EnumEntriesKt.a(bVarArr$values);
        }

        private b(String str, int i, int i2) {
            this.mask = 1 << (i2 - 1);
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        public final int getMask() {
            return this.mask;
        }
    }

    boolean a();

    boolean b();

    boolean c();

    Object d(int i, Continuation<? super Unit> continuation);

    boolean e();

    boolean f(int available);

    Object g(Continuation<? super Boolean> continuation);

    Object h(Continuation<? super Boolean> continuation);

    boolean i();

    Object j(Continuation<? super Boolean> continuation);

    Object k(Continuation<? super Boolean> continuation);

    Object l(Continuation<? super Boolean> continuation);

    boolean m();

    Object n(Continuation<? super Boolean> continuation);
}
