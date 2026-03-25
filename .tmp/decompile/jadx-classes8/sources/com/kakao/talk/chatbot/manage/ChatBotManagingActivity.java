package com.kakao.talk.chatbot.manage;

import L00.U1;
import L3.a;
import Ro.ChatBotListUiModel;
import Ro.l;
import S2.L0;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.activity.ComponentActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.insets.ProtectionLayout;
import androidx.fragment.app.K;
import androidx.lifecycle.C;
import androidx.lifecycle.N;
import androidx.lifecycle.U;
import androidx.lifecycle.k0;
import androidx.lifecycle.l0;
import androidx.lifecycle.m0;
import androidx.lifecycle.s;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.activity.i;
import com.kakao.talk.chatbot.manage.ChatBotManagingActivity;
import com.kakao.talk.chatbot.model.ChatBotModel;
import com.kakao.talk.core.ui.widget.TdAppBar;
import com.kakao.talk.core.ui.widget.dialog.b;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import eA.C1938i;
import es.C2157g;
import es.C2230k1;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import ry0.C0842q;
import ry0.C0880a;
import ry0.C0889j;
import ry0.C1002e;
import ry0.C3093Z;
import ry0.C3230H;
import ry0.EnumC1003f;
import ry0.EnumC1925a;
import ry0.InterfaceC0881b;
import ry0.M;
import ry0.O;

/* JADX INFO: compiled from: ChatBotManagingActivity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 .2\u00020\u00012\u00020\u0002:\u0001/B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0019\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u001f\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u0004R\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u001b\u0010)\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u00060"}, d2 = {"Lcom/kakao/talk/chatbot/manage/ChatBotManagingActivity;", "Lcom/kakao/talk/activity/d;", "Lcom/kakao/talk/activity/i;", "<init>", "()V", "", "n5", "p5", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "contentView", "LS2/L0;", "insets", "C4", "(Landroid/view/View;LS2/L0;)LS2/L0;", "d5", "m5", "", "chatBotProfileId", "", "chatBotName", "f5", "(JLjava/lang/String;)V", "k5", "i5", "Les/g;", "L", "Les/g;", "binding", "LPo/a;", "M", "LPo/a;", "chatBotListAdapter", "LPo/j;", "N", "Lkotlin/Lazy;", "j5", "()LPo/j;", "chatBotManagingViewModel", "Lcom/kakao/talk/activity/i$a;", "t3", "()Lcom/kakao/talk/activity/i$a;", "themeApplyType", "O", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class ChatBotManagingActivity extends com.kakao.talk.activity.d implements i {

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int P = 8;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public C2157g binding;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public C0880a chatBotListAdapter;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public final Lazy chatBotManagingViewModel = new k0(Reflection.c(C0889j.class), new g(this), new f(this), new h(null, this));

    /* JADX INFO: renamed from: com.kakao.talk.chatbot.manage.ChatBotManagingActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ChatBotManagingActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/kakao/talk/chatbot/manage/ChatBotManagingActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "chatRoomId", "", "a", "(Landroid/content/Context;J)V", "", "EXTRA_CHAT_ROOM_ID", "Ljava/lang/String;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(Context context, long chatRoomId) {
            Intrinsics.j(context, "context");
            Intent intent = new Intent(context, (Class<?>) ChatBotManagingActivity.class);
            intent.putExtra("chat_room_id", chatRoomId);
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: ChatBotManagingActivity.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/kakao/talk/chatbot/manage/ChatBotManagingActivity$b", "LPo/b;", "", "profileId", "", "a", "(J)V", "LRo/l;", "model", "", "isRecommendedBot", "c", "(LRo/l;Z)V", "b", "(LRo/l;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements InterfaceC0881b {
        public b() {
        }

        @Override // ry0.InterfaceC0881b
        public void a(long profileId) {
            ChatBotManagingActivity.this.j5().S2(profileId);
        }

        @Override // ry0.InterfaceC0881b
        public void b(l model) {
            Intrinsics.j(model, "model");
            ChatBotManagingActivity.this.j5().u2(model);
        }

        @Override // ry0.InterfaceC0881b
        public void c(l model, boolean isRecommendedBot) {
            Intrinsics.j(model, "model");
            EnumC1925a.A071.action(isRecommendedBot ? 8 : 3).e("pfid", String.valueOf(model.getProfileId())).h();
            ChatBotManagingActivity.this.j5().M2(model);
        }
    }

    /* JADX INFO: compiled from: ChatBotManagingActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatbot.manage.ChatBotManagingActivity$observeEvents$1", f = "ChatBotManagingActivity.kt", l = {112}, m = "invokeSuspend")
    public static final class c extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: compiled from: ChatBotManagingActivity.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.chatbot.manage.ChatBotManagingActivity$observeEvents$1$1", f = "ChatBotManagingActivity.kt", l = {}, m = "invokeSuspend")
        public static final class a extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public final /* synthetic */ ChatBotManagingActivity E;

            /* JADX INFO: renamed from: com.kakao.talk.chatbot.manage.ChatBotManagingActivity$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ChatBotManagingActivity.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "com.kakao.talk.chatbot.manage.ChatBotManagingActivity$observeEvents$1$1$1", f = "ChatBotManagingActivity.kt", l = {114}, m = "invokeSuspend")
            public static final class C0231a extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
                public int C;
                public final /* synthetic */ ChatBotManagingActivity D;

                /* JADX INFO: renamed from: com.kakao.talk.chatbot.manage.ChatBotManagingActivity$c$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: ChatBotManagingActivity.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class C0232a<T> implements uy0.h {
                    public final /* synthetic */ ChatBotManagingActivity C;

                    public C0232a(ChatBotManagingActivity chatBotManagingActivity) {
                        this.C = chatBotManagingActivity;
                    }

                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                        C1002e.INSTANCE.a(EnumC1003f.SERVICE_GUIDE).show(this.C.getSupportFragmentManager(), "ChatBotServiceInfoFragment");
                        EnumC1925a.C002.action(251).e("r", "cb").h();
                        return Unit.a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0231a(ChatBotManagingActivity chatBotManagingActivity, Continuation<? super C0231a> continuation) {
                    super(2, continuation);
                    this.D = chatBotManagingActivity;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0231a(this.D, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object objF = rx0.a.f();
                    int i = this.C;
                    if (i == 0) {
                        ResultKt.b(obj);
                        uy0.g<Unit> gVarI2 = this.D.j5().I2();
                        C0232a c0232a = new C0232a(this.D);
                        this.C = 1;
                        if (gVarI2.collect(c0232a, this) == objF) {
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

            /* JADX INFO: compiled from: ChatBotManagingActivity.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "com.kakao.talk.chatbot.manage.ChatBotManagingActivity$observeEvents$1$1$2", f = "ChatBotManagingActivity.kt", l = {125}, m = "invokeSuspend")
            public static final class b extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
                public int C;
                public final /* synthetic */ ChatBotManagingActivity D;

                /* JADX INFO: renamed from: com.kakao.talk.chatbot.manage.ChatBotManagingActivity$c$a$b$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: ChatBotManagingActivity.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class C0233a<T> implements uy0.h {
                    public final /* synthetic */ ChatBotManagingActivity C;

                    public C0233a(ChatBotManagingActivity chatBotManagingActivity) {
                        this.C = chatBotManagingActivity;
                    }

                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(ChatBotModel chatBotModel, Continuation<? super Unit> continuation) {
                        C0842q.Companion companion = C0842q.INSTANCE;
                        long profileId = chatBotModel.getProfileId();
                        String profileName = chatBotModel.getProfileName();
                        String profileImage = chatBotModel.getProfileImage();
                        if (profileImage == null) {
                            profileImage = "";
                        }
                        companion.a(profileId, profileName, profileImage, this.C.j5().getChatRoomId(), chatBotModel.getId(), this.C.j5().N2(chatBotModel.getProfileId()), "entryBySideMenu").show(this.C.getSupportFragmentManager(), "ChatBotGuideFragment");
                        return Unit.a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(ChatBotManagingActivity chatBotManagingActivity, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.D = chatBotManagingActivity;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.D, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object objF = rx0.a.f();
                    int i = this.C;
                    if (i == 0) {
                        ResultKt.b(obj);
                        uy0.g<ChatBotModel> gVarF2 = this.D.j5().F2();
                        C0233a c0233a = new C0233a(this.D);
                        this.C = 1;
                        if (gVarF2.collect(c0233a, this) == objF) {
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

            /* JADX INFO: renamed from: com.kakao.talk.chatbot.manage.ChatBotManagingActivity$c$a$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ChatBotManagingActivity.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "com.kakao.talk.chatbot.manage.ChatBotManagingActivity$observeEvents$1$1$3", f = "ChatBotManagingActivity.kt", l = {140}, m = "invokeSuspend")
            public static final class C0234c extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
                public int C;
                public final /* synthetic */ ChatBotManagingActivity D;

                /* JADX INFO: renamed from: com.kakao.talk.chatbot.manage.ChatBotManagingActivity$c$a$c$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: ChatBotManagingActivity.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class C0235a<T> implements uy0.h {
                    public final /* synthetic */ ChatBotManagingActivity C;

                    public C0235a(ChatBotManagingActivity chatBotManagingActivity) {
                        this.C = chatBotManagingActivity;
                    }

                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(String str, Continuation<? super Unit> continuation) {
                        if (str.length() > 0) {
                            P40.a.a.c(this.C, str);
                        }
                        this.C.finish();
                        Tp.a.a.b(new C1938i(116, null, 2, null));
                        return Unit.a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0234c(ChatBotManagingActivity chatBotManagingActivity, Continuation<? super C0234c> continuation) {
                    super(2, continuation);
                    this.D = chatBotManagingActivity;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0234c(this.D, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object objF = rx0.a.f();
                    int i = this.C;
                    if (i == 0) {
                        ResultKt.b(obj);
                        uy0.g<String> gVarV2 = this.D.j5().v2();
                        C0235a c0235a = new C0235a(this.D);
                        this.C = 1;
                        if (gVarV2.collect(c0235a, this) == objF) {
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

            /* JADX INFO: compiled from: ChatBotManagingActivity.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "com.kakao.talk.chatbot.manage.ChatBotManagingActivity$observeEvents$1$1$4", f = "ChatBotManagingActivity.kt", l = {150}, m = "invokeSuspend")
            public static final class d extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
                public int C;
                public final /* synthetic */ ChatBotManagingActivity D;

                /* JADX INFO: renamed from: com.kakao.talk.chatbot.manage.ChatBotManagingActivity$c$a$d$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: ChatBotManagingActivity.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class C0236a<T> implements uy0.h {
                    public static final C0236a<T> C = new C0236a<>();

                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(String str, Continuation<? super Unit> continuation) {
                        if (!StringsKt__StringsKt.z0(str)) {
                            C3093Z.h(str, 0, null, 6, null);
                        }
                        return Unit.a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public d(ChatBotManagingActivity chatBotManagingActivity, Continuation<? super d> continuation) {
                    super(2, continuation);
                    this.D = chatBotManagingActivity;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new d(this.D, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object objF = rx0.a.f();
                    int i = this.C;
                    if (i == 0) {
                        ResultKt.b(obj);
                        uy0.g<String> gVarK2 = this.D.j5().K2();
                        uy0.h hVar = C0236a.C;
                        this.C = 1;
                        if (gVarK2.collect(hVar, this) == objF) {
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

            /* JADX INFO: compiled from: ChatBotManagingActivity.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "com.kakao.talk.chatbot.manage.ChatBotManagingActivity$observeEvents$1$1$5", f = "ChatBotManagingActivity.kt", l = {158}, m = "invokeSuspend")
            public static final class e extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
                public int C;
                public final /* synthetic */ ChatBotManagingActivity D;

                /* JADX INFO: renamed from: com.kakao.talk.chatbot.manage.ChatBotManagingActivity$c$a$e$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: ChatBotManagingActivity.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class C0237a<T> implements uy0.h {
                    public final /* synthetic */ ChatBotManagingActivity C;

                    public C0237a(ChatBotManagingActivity chatBotManagingActivity) {
                        this.C = chatBotManagingActivity;
                    }

                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(String str, Continuation<? super Unit> continuation) {
                        C2157g c2157g = this.C.binding;
                        if (c2157g == null) {
                            Intrinsics.B("binding");
                            c2157g = null;
                        }
                        c2157g.f.setDescriptionText(str);
                        return Unit.a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public e(ChatBotManagingActivity chatBotManagingActivity, Continuation<? super e> continuation) {
                    super(2, continuation);
                    this.D = chatBotManagingActivity;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new e(this.D, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object objF = rx0.a.f();
                    int i = this.C;
                    if (i == 0) {
                        ResultKt.b(obj);
                        uy0.g<String> gVarE2 = this.D.j5().E2();
                        C0237a c0237a = new C0237a(this.D);
                        this.C = 1;
                        if (gVarE2.collect(c0237a, this) == objF) {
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

            /* JADX INFO: compiled from: ChatBotManagingActivity.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "com.kakao.talk.chatbot.manage.ChatBotManagingActivity$observeEvents$1$1$6", f = "ChatBotManagingActivity.kt", l = {164}, m = "invokeSuspend")
            public static final class f extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
                public int C;
                public final /* synthetic */ ChatBotManagingActivity D;

                /* JADX INFO: renamed from: com.kakao.talk.chatbot.manage.ChatBotManagingActivity$c$a$f$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: ChatBotManagingActivity.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class C0238a<T> implements uy0.h {
                    public final /* synthetic */ ChatBotManagingActivity C;

                    public C0238a(ChatBotManagingActivity chatBotManagingActivity) {
                        this.C = chatBotManagingActivity;
                    }

                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(String str, Continuation<? super Unit> continuation) {
                        C2157g c2157g = this.C.binding;
                        if (c2157g == null) {
                            Intrinsics.B("binding");
                            c2157g = null;
                        }
                        c2157g.d.setDescriptionText(str);
                        return Unit.a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public f(ChatBotManagingActivity chatBotManagingActivity, Continuation<? super f> continuation) {
                    super(2, continuation);
                    this.D = chatBotManagingActivity;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new f(this.D, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object objF = rx0.a.f();
                    int i = this.C;
                    if (i == 0) {
                        ResultKt.b(obj);
                        uy0.g<String> gVarG2 = this.D.j5().G2();
                        C0238a c0238a = new C0238a(this.D);
                        this.C = 1;
                        if (gVarG2.collect(c0238a, this) == objF) {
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

            /* JADX INFO: compiled from: ChatBotManagingActivity.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "com.kakao.talk.chatbot.manage.ChatBotManagingActivity$observeEvents$1$1$7", f = "ChatBotManagingActivity.kt", l = {170}, m = "invokeSuspend")
            public static final class g extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
                public int C;
                public final /* synthetic */ ChatBotManagingActivity D;

                /* JADX INFO: renamed from: com.kakao.talk.chatbot.manage.ChatBotManagingActivity$c$a$g$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: ChatBotManagingActivity.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class C0239a<T> implements uy0.h {
                    public final /* synthetic */ ChatBotManagingActivity C;

                    public C0239a(ChatBotManagingActivity chatBotManagingActivity) {
                        this.C = chatBotManagingActivity;
                    }

                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(l lVar, Continuation<? super Unit> continuation) {
                        this.C.f5(lVar.getProfileId(), lVar.getName());
                        return Unit.a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public g(ChatBotManagingActivity chatBotManagingActivity, Continuation<? super g> continuation) {
                    super(2, continuation);
                    this.D = chatBotManagingActivity;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new g(this.D, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object objF = rx0.a.f();
                    int i = this.C;
                    if (i == 0) {
                        ResultKt.b(obj);
                        uy0.g<l> gVarW2 = this.D.j5().w2();
                        C0239a c0239a = new C0239a(this.D);
                        this.C = 1;
                        if (gVarW2.collect(c0239a, this) == objF) {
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

            /* JADX INFO: compiled from: ChatBotManagingActivity.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "com.kakao.talk.chatbot.manage.ChatBotManagingActivity$observeEvents$1$1$8", f = "ChatBotManagingActivity.kt", l = {176}, m = "invokeSuspend")
            public static final class h extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
                public int C;
                public final /* synthetic */ ChatBotManagingActivity D;

                /* JADX INFO: renamed from: com.kakao.talk.chatbot.manage.ChatBotManagingActivity$c$a$h$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: ChatBotManagingActivity.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class C0240a<T> implements uy0.h {
                    public final /* synthetic */ ChatBotManagingActivity C;

                    public C0240a(ChatBotManagingActivity chatBotManagingActivity) {
                        this.C = chatBotManagingActivity;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final Object a(boolean z, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                        if (z) {
                            C3230H.E(this.C, false, null, null, null, 30, null);
                        } else {
                            if (z) {
                                throw new NoWhenBranchMatchedException();
                            }
                            C3230H.k();
                        }
                        return Unit.a;
                    }

                    public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                        return a(((Boolean) obj).booleanValue(), continuation);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public h(ChatBotManagingActivity chatBotManagingActivity, Continuation<? super h> continuation) {
                    super(2, continuation);
                    this.D = chatBotManagingActivity;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new h(this.D, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object objF = rx0.a.f();
                    int i = this.C;
                    if (i == 0) {
                        ResultKt.b(obj);
                        uy0.g<Boolean> gVarH2 = this.D.j5().H2();
                        C0240a c0240a = new C0240a(this.D);
                        this.C = 1;
                        if (gVarH2.collect(c0240a, this) == objF) {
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

            /* JADX INFO: compiled from: ChatBotManagingActivity.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "com.kakao.talk.chatbot.manage.ChatBotManagingActivity$observeEvents$1$1$9", f = "ChatBotManagingActivity.kt", l = {190}, m = "invokeSuspend")
            public static final class i extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
                public int C;
                public final /* synthetic */ ChatBotManagingActivity D;

                /* JADX INFO: renamed from: com.kakao.talk.chatbot.manage.ChatBotManagingActivity$c$a$i$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: ChatBotManagingActivity.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class C0241a<T> implements uy0.h {
                    public final /* synthetic */ ChatBotManagingActivity C;

                    /* JADX INFO: renamed from: com.kakao.talk.chatbot.manage.ChatBotManagingActivity$c$a$i$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: ChatBotManagingActivity.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    public /* synthetic */ class C0242a {
                        public static final /* synthetic */ int[] a;

                        static {
                            int[] iArr = new int[Ro.g.values().length];
                            try {
                                iArr[Ro.g.LOADING.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            try {
                                iArr[Ro.g.LOADED.ordinal()] = 2;
                            } catch (NoSuchFieldError unused2) {
                            }
                            try {
                                iArr[Ro.g.ERROR.ordinal()] = 3;
                            } catch (NoSuchFieldError unused3) {
                            }
                            try {
                                iArr[Ro.g.INVALID.ordinal()] = 4;
                            } catch (NoSuchFieldError unused4) {
                            }
                            a = iArr;
                        }
                    }

                    public C0241a(ChatBotManagingActivity chatBotManagingActivity) {
                        this.C = chatBotManagingActivity;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(Ro.g gVar, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                        int i = C0242a.a[gVar.ordinal()];
                        C2157g c2157g = null;
                        if (i == 1 || i == 2) {
                            C2157g c2157g2 = this.C.binding;
                            if (c2157g2 == null) {
                                Intrinsics.B("binding");
                                c2157g2 = null;
                            }
                            RecyclerView recyclerView = c2157g2.b;
                            Intrinsics.i(recyclerView, "chatBotList");
                            s50.h.o(recyclerView);
                            C2157g c2157g3 = this.C.binding;
                            if (c2157g3 == null) {
                                Intrinsics.B("binding");
                                c2157g3 = null;
                            }
                            ConstraintLayout constraintLayout = c2157g3.f;
                            Intrinsics.i(constraintLayout, "refreshView");
                            s50.h.e(constraintLayout);
                            C2157g c2157g4 = this.C.binding;
                            if (c2157g4 == null) {
                                Intrinsics.B("binding");
                            } else {
                                c2157g = c2157g4;
                            }
                            ConstraintLayout constraintLayout2 = c2157g.d;
                            Intrinsics.i(constraintLayout2, "invalidReason");
                            s50.h.e(constraintLayout2);
                        } else if (i == 3) {
                            C2157g c2157g5 = this.C.binding;
                            if (c2157g5 == null) {
                                Intrinsics.B("binding");
                                c2157g5 = null;
                            }
                            ConstraintLayout constraintLayout3 = c2157g5.f;
                            Intrinsics.i(constraintLayout3, "refreshView");
                            s50.h.o(constraintLayout3);
                            C2157g c2157g6 = this.C.binding;
                            if (c2157g6 == null) {
                                Intrinsics.B("binding");
                                c2157g6 = null;
                            }
                            RecyclerView recyclerView2 = c2157g6.b;
                            Intrinsics.i(recyclerView2, "chatBotList");
                            s50.h.e(recyclerView2);
                            C2157g c2157g7 = this.C.binding;
                            if (c2157g7 == null) {
                                Intrinsics.B("binding");
                            } else {
                                c2157g = c2157g7;
                            }
                            ConstraintLayout constraintLayout4 = c2157g.d;
                            Intrinsics.i(constraintLayout4, "invalidReason");
                            s50.h.e(constraintLayout4);
                        } else {
                            if (i != 4) {
                                throw new NoWhenBranchMatchedException();
                            }
                            C2157g c2157g8 = this.C.binding;
                            if (c2157g8 == null) {
                                Intrinsics.B("binding");
                                c2157g8 = null;
                            }
                            ConstraintLayout constraintLayout5 = c2157g8.f;
                            Intrinsics.i(constraintLayout5, "refreshView");
                            s50.h.e(constraintLayout5);
                            C2157g c2157g9 = this.C.binding;
                            if (c2157g9 == null) {
                                Intrinsics.B("binding");
                                c2157g9 = null;
                            }
                            RecyclerView recyclerView3 = c2157g9.b;
                            Intrinsics.i(recyclerView3, "chatBotList");
                            s50.h.e(recyclerView3);
                            C2157g c2157g10 = this.C.binding;
                            if (c2157g10 == null) {
                                Intrinsics.B("binding");
                            } else {
                                c2157g = c2157g10;
                            }
                            ConstraintLayout constraintLayout6 = c2157g.d;
                            Intrinsics.i(constraintLayout6, "invalidReason");
                            s50.h.o(constraintLayout6);
                        }
                        return Unit.a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public i(ChatBotManagingActivity chatBotManagingActivity, Continuation<? super i> continuation) {
                    super(2, continuation);
                    this.D = chatBotManagingActivity;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new i(this.D, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object objF = rx0.a.f();
                    int i = this.C;
                    if (i == 0) {
                        ResultKt.b(obj);
                        uy0.g<Ro.g> gVarA2 = this.D.j5().A2();
                        C0241a c0241a = new C0241a(this.D);
                        this.C = 1;
                        if (gVarA2.collect(c0241a, this) == objF) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ChatBotManagingActivity chatBotManagingActivity, Continuation<? super a> continuation) {
                super(2, continuation);
                this.E = chatBotManagingActivity;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.E, continuation);
                aVar.D = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                M m = (M) this.D;
                ry0.i.d(m, (CoroutineContext) null, (O) null, new C0231a(this.E, null), 3, (Object) null);
                ry0.i.d(m, (CoroutineContext) null, (O) null, new b(this.E, null), 3, (Object) null);
                ry0.i.d(m, (CoroutineContext) null, (O) null, new C0234c(this.E, null), 3, (Object) null);
                ry0.i.d(m, (CoroutineContext) null, (O) null, new d(this.E, null), 3, (Object) null);
                ry0.i.d(m, (CoroutineContext) null, (O) null, new e(this.E, null), 3, (Object) null);
                ry0.i.d(m, (CoroutineContext) null, (O) null, new f(this.E, null), 3, (Object) null);
                ry0.i.d(m, (CoroutineContext) null, (O) null, new g(this.E, null), 3, (Object) null);
                ry0.i.d(m, (CoroutineContext) null, (O) null, new h(this.E, null), 3, (Object) null);
                ry0.i.d(m, (CoroutineContext) null, (O) null, new i(this.E, null), 3, (Object) null);
                return Unit.a;
            }

            public final Object invoke(M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatBotManagingActivity.this.new c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                ChatBotManagingActivity chatBotManagingActivity = ChatBotManagingActivity.this;
                s.b bVar = s.b.STARTED;
                a aVar = new a(chatBotManagingActivity, null);
                this.C = 1;
                if (U.b(chatBotManagingActivity, bVar, aVar, this) == objF) {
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

    /* JADX INFO: compiled from: View.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JW\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"androidx/core/view/ViewKt$doOnNextLayout$1", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/View;", "view", "", "left", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "core-ktx_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class d implements View.OnLayoutChangeListener {
        public d() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            view.removeOnLayoutChangeListener(this);
            ChatBotManagingActivity.this.j5().P2();
        }
    }

    /* JADX INFO: compiled from: ChatBotManagingActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class e implements N, FunctionAdapter {
        public final /* synthetic */ Function1 C;

        public e(Function1 function1) {
            Intrinsics.j(function1, "function");
            this.C = function1;
        }

        public final Function<?> b() {
            return this.C;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof N) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.e(b(), ((FunctionAdapter) obj).b());
            }
            return false;
        }

        public final int hashCode() {
            return b().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.C.invoke(obj);
        }
    }

    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/lifecycle/l0$c;", "invoke", "()Landroidx/lifecycle/l0$c;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class f extends Lambda implements Function0<l0.c> {
        public final /* synthetic */ ComponentActivity C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ComponentActivity componentActivity) {
            super(0);
            this.C = componentActivity;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final l0.c m20invoke() {
            return this.C.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/lifecycle/m0;", "invoke", "()Landroidx/lifecycle/m0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class g extends Lambda implements Function0<m0> {
        public final /* synthetic */ ComponentActivity C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(ComponentActivity componentActivity) {
            super(0);
            this.C = componentActivity;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final m0 m21invoke() {
            return this.C.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "LL3/a;", "invoke", "()LL3/a;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class h extends Lambda implements Function0<a> {
        public final /* synthetic */ Function0 C;
        public final /* synthetic */ ComponentActivity D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Function0 function0, ComponentActivity componentActivity) {
            super(0);
            this.C = function0;
            this.D = componentActivity;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final a m22invoke() {
            a aVar;
            Function0 function0 = this.C;
            return (function0 == null || (aVar = (a) function0.invoke()) == null) ? this.D.getDefaultViewModelCreationExtras() : aVar;
        }
    }

    public static final Unit e5(ChatBotManagingActivity chatBotManagingActivity, View view) {
        Intrinsics.j(view, "it");
        chatBotManagingActivity.j5().P2();
        return Unit.a;
    }

    public static final Unit g5(ChatBotManagingActivity chatBotManagingActivity, long j, String str, Dialog dialog, Object obj) {
        Intrinsics.j(dialog, "dialog");
        chatBotManagingActivity.j5().O2(j, str);
        dialog.dismiss();
        return Unit.a;
    }

    public static final Unit h5(Dialog dialog, Object obj) {
        Intrinsics.j(dialog, "dialog");
        dialog.dismiss();
        return Unit.a;
    }

    public static final Unit l5(ChatBotManagingActivity chatBotManagingActivity, ChatBotListUiModel chatBotListUiModel) {
        C0880a c0880a = chatBotManagingActivity.chatBotListAdapter;
        if (c0880a == null) {
            Intrinsics.B("chatBotListAdapter");
            c0880a = null;
        }
        c0880a.u(chatBotListUiModel.a());
        return Unit.a;
    }

    private final void n5() {
        getSupportFragmentManager().K1("chatBotGuideResultKey", this, new K() { // from class: Po.h
            public final void a(String str, Bundle bundle) {
                ChatBotManagingActivity.o5(this.a, str, bundle);
            }
        });
    }

    public static final void o5(ChatBotManagingActivity chatBotManagingActivity, String str, Bundle bundle) {
        Intrinsics.j(str, "key");
        Intrinsics.j(bundle, "result");
        if (str.hashCode() == -1382746475 && str.equals("chatBotGuideResultKey")) {
            chatBotManagingActivity.finish();
        }
    }

    private final void p5() {
        ry0.i.d(C.a(this), (CoroutineContext) null, (O) null, new c(null), 3, (Object) null);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public L0 C4(View contentView, L0 insets) {
        Intrinsics.j(contentView, "contentView");
        Intrinsics.j(insets, "insets");
        G2.b bVarA = S2.L0.a(insets);
        C2157g c2157g = this.binding;
        C2157g c2157g2 = null;
        if (c2157g == null) {
            Intrinsics.B("binding");
            c2157g = null;
        }
        LinearLayout linearLayout = c2157g.c;
        Intrinsics.i(linearLayout, "chatbotContentContainer");
        linearLayout.setPadding(bVarA.a, bVarA.b, bVarA.c, linearLayout.getPaddingBottom());
        C2157g c2157g3 = this.binding;
        if (c2157g3 == null) {
            Intrinsics.B("binding");
            c2157g3 = null;
        }
        RecyclerView recyclerView = c2157g3.b;
        Intrinsics.i(recyclerView, "chatBotList");
        recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), bVarA.d);
        C2157g c2157g4 = this.binding;
        if (c2157g4 == null) {
            Intrinsics.B("binding");
            c2157g4 = null;
        }
        ConstraintLayout constraintLayout = c2157g4.f;
        Intrinsics.i(constraintLayout, "refreshView");
        constraintLayout.setPadding(constraintLayout.getPaddingLeft(), constraintLayout.getPaddingTop(), constraintLayout.getPaddingRight(), bVarA.d);
        C2157g c2157g5 = this.binding;
        if (c2157g5 == null) {
            Intrinsics.B("binding");
        } else {
            c2157g2 = c2157g5;
        }
        ConstraintLayout constraintLayout2 = c2157g2.d;
        Intrinsics.i(constraintLayout2, "invalidReason");
        constraintLayout2.setPadding(constraintLayout2.getPaddingLeft(), constraintLayout2.getPaddingTop(), constraintLayout2.getPaddingRight(), bVarA.d);
        L0 l0 = L0.b;
        Intrinsics.i(l0, "with(...)");
        return l0;
    }

    public final void d5() {
        C2157g c2157g = this.binding;
        if (c2157g == null) {
            Intrinsics.B("binding");
            c2157g = null;
        }
        TdEmptyView.L(c2157g.f, false, new Function1() { // from class: Po.d
            public final Object invoke(Object obj) {
                return ChatBotManagingActivity.e5(this.C, (View) obj);
            }
        }, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f5(final long chatBotProfileId, final String chatBotName) {
        String strA = U1.a(chatBotName);
        if (strA == null) {
            strA = "";
        }
        String string = getString(2132017761, chatBotName + strA);
        Intrinsics.i(string, "getString(...)");
        b.Companion companion = com.kakao.talk.core.ui.widget.dialog.b.INSTANCE;
        C2157g c2157g = this.binding;
        if (c2157g == null) {
            Intrinsics.B("binding");
            c2157g = null;
        }
        Context context = c2157g.getRoot().getContext();
        Intrinsics.i(context, "getContext(...)");
        b.Companion.d(companion, context, null, 2, null).e0(2132017762).F(string).v(false).S(2132017165, new Function2() { // from class: Po.f
            public final Object invoke(Object obj, Object obj2) {
                return ChatBotManagingActivity.g5(this.C, chatBotProfileId, chatBotName, (Dialog) obj, obj2);
            }
        }).G(2132017156, new Function2() { // from class: Po.g
            public final Object invoke(Object obj, Object obj2) {
                return ChatBotManagingActivity.h5((Dialog) obj, obj2);
            }
        }).k0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i5() {
        long longExtra = getIntent().getLongExtra("chat_room_id", -1L);
        if (longExtra == -1) {
            finish();
        } else {
            j5().V2(longExtra);
        }
    }

    public final C0889j j5() {
        return (C0889j) this.chatBotManagingViewModel.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k5() {
        C2157g c2157g = this.binding;
        C0880a c0880a = null;
        if (c2157g == null) {
            Intrinsics.B("binding");
            c2157g = null;
        }
        c2157g.b.setLayoutManager(new LinearLayoutManager(this));
        this.chatBotListAdapter = new C0880a(new b());
        C2157g c2157g2 = this.binding;
        if (c2157g2 == null) {
            Intrinsics.B("binding");
            c2157g2 = null;
        }
        RecyclerView recyclerView = c2157g2.b;
        C0880a c0880a2 = this.chatBotListAdapter;
        if (c0880a2 == null) {
            Intrinsics.B("chatBotListAdapter");
        } else {
            c0880a = c0880a2;
        }
        recyclerView.setAdapter(c0880a);
        j5().x2().j(this, new e(new Function1() { // from class: Po.e
            public final Object invoke(Object obj) {
                return ChatBotManagingActivity.l5(this.C, (ChatBotListUiModel) obj);
            }
        }));
        j5().L2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m5() {
        C2230k1 c2230k1C = C2230k1.c(getLayoutInflater());
        Intrinsics.i(c2230k1C, "inflate(...)");
        C2157g c2157g = this.binding;
        if (c2157g == null) {
            Intrinsics.B("binding");
            c2157g = null;
        }
        TdAppBar tdAppBar = c2157g.g;
        ConstraintLayout root = c2230k1C.getRoot();
        Intrinsics.i(root, "getRoot(...)");
        tdAppBar.setTitleWithCustomView(root);
        c2230k1C.c.setContentDescription(getString(2132017760) + " beta");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C2157g c2157gC = C2157g.c(getLayoutInflater());
        this.binding = c2157gC;
        C2157g c2157g = null;
        if (c2157gC == null) {
            Intrinsics.B("binding");
            c2157gC = null;
        }
        ProtectionLayout root = c2157gC.getRoot();
        Intrinsics.i(root, "getRoot(...)");
        I4(root, false);
        C2157g c2157g2 = this.binding;
        if (c2157g2 == null) {
            Intrinsics.B("binding");
            c2157g2 = null;
        }
        setSupportActionBar(c2157g2.g);
        u.a supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.v(true);
        }
        C2157g c2157g3 = this.binding;
        if (c2157g3 == null) {
            Intrinsics.B("binding");
            c2157g3 = null;
        }
        ProtectionLayout protectionLayout = c2157g3.e;
        Intrinsics.i(protectionLayout, "protection");
        S2.h.c(protectionLayout, 0, getColor(2131100157));
        n5();
        m5();
        i5();
        p5();
        d5();
        k5();
        C2157g c2157g4 = this.binding;
        if (c2157g4 == null) {
            Intrinsics.B("binding");
        } else {
            c2157g = c2157g4;
        }
        ProtectionLayout root2 = c2157g.getRoot();
        Intrinsics.i(root2, "getRoot(...)");
        if (!root2.isLaidOut() || root2.isLayoutRequested()) {
            root2.addOnLayoutChangeListener(new d());
        } else {
            j5().P2();
        }
    }

    public i.a t3() {
        return i.a.DARK;
    }
}
