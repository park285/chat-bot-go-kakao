package ry0;

import EU.x;
import L3.a;
import N2.c;
import Ro.AiChatBotGuideUiModel;
import S2.L0;
import S2.i0;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.B;
import androidx.lifecycle.C;
import androidx.lifecycle.U;
import androidx.lifecycle.l0;
import androidx.lifecycle.m0;
import androidx.lifecycle.n0;
import androidx.lifecycle.p;
import androidx.lifecycle.s;
import com.google.android.material.button.MaterialButton;
import com.kakao.talk.module.webview.contract.WebViewModuleFacade;
import com.kakao.talk.widget.ProfileView;
import com.kakao.talk.widget.RoundConstraintLayout;
import es.C2072b4;
import es.C2123e1;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.w;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import rx0.a;
import ry0.C0710j;
import ry0.C0842q;
import ry0.C3093Z;
import ry0.C3174n;
import ry0.EnumC1925a;
import ry0.O;
import ry0.i;
import s50.b;
import yM.t;

/* JADX INFO: renamed from: Oo.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatBotGuideFragment.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\r\b\u0007\u0018\u0000 D2\u00020\u0001:\u0001EB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0010\u001a\u00020\r*\u00020\r2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J+\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001b\u0010\n\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b+\u0010,R\u001b\u00100\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010%\u001a\u0004\b.\u0010/R\u001b\u00103\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010%\u001a\u0004\b2\u0010/R\u001b\u0010\t\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010%\u001a\u0004\b5\u0010,R\u001b\u00108\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010%\u001a\u0004\b7\u0010/R\u001b\u0010=\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010%\u001a\u0004\b;\u0010<R\u001b\u0010@\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010%\u001a\u0004\b?\u0010/R\u0014\u0010C\u001a\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bA\u0010B¨\u0006F"}, d2 = {"LOo/q;", "Lrr/n;", "<init>", "()V", "", "t6", "d6", "x6", "", "chatId", "chatBotProfileId", "A6", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/net/Uri;", "", "map", "W5", "(Landroid/net/Uri;Ljava/util/Map;)Landroid/net/Uri;", "y6", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Les/b4;", "V0", "Les/b4;", "_binding", "LOo/t;", "i1", "Lkotlin/Lazy;", "m6", "()LOo/t;", "chatBotGuideViewModel", "", "x1", "o6", "()J", "y1", "p6", "()Ljava/lang/String;", "chatBotProfileName", "A1", "q6", "chatBotProfileUrl", "B1", "r6", "C1", "n6", "chatBotId", "", "Q1", "v6", "()Z", "isAlreadyAdded", "V1", "s6", "entryForTrack", "l6", "()Les/b4;", "binding", "X1", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0842q extends C3174n {

    /* JADX INFO: renamed from: X1, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int i2 = 8;
    public static final String x2 = "https://" + C0710j.s0 + "/chatbot/front";

    /* JADX INFO: renamed from: A1, reason: from kotlin metadata */
    public final Lazy chatBotProfileUrl;

    /* JADX INFO: renamed from: B1, reason: from kotlin metadata */
    public final Lazy chatId;

    /* JADX INFO: renamed from: C1, reason: from kotlin metadata */
    public final Lazy chatBotId;

    /* JADX INFO: renamed from: Q1, reason: from kotlin metadata */
    public final Lazy isAlreadyAdded;

    /* JADX INFO: renamed from: V0, reason: from kotlin metadata */
    public C2072b4 _binding;

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    public final Lazy entryForTrack;

    /* JADX INFO: renamed from: i1, reason: from kotlin metadata */
    public final Lazy chatBotGuideViewModel;

    /* JADX INFO: renamed from: x1, reason: from kotlin metadata */
    public final Lazy chatBotProfileId;

    /* JADX INFO: renamed from: y1, reason: from kotlin metadata */
    public final Lazy chatBotProfileName;

    /* JADX INFO: renamed from: Oo.q$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ChatBotGuideFragment.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JM\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0012R\u0014\u0010\u0018\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0012R\u0014\u0010\u001a\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0012R\u0014\u0010\u001b\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0012R\u0014\u0010\u001c\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0012R\u0014\u0010\u001d\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0012R\u0014\u0010\u001e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0012R\u0014\u0010\u001f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0012R\u0014\u0010 \u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u0012¨\u0006!"}, d2 = {"LOo/q$a;", "", "<init>", "()V", "", "chatBotProfileId", "", "profileName", "profileUrl", "chatId", "chatBotId", "", "isAlreadyAdded", "entryForTrack", "LOo/q;", "a", "(JLjava/lang/String;Ljava/lang/String;JLjava/lang/String;ZLjava/lang/String;)LOo/q;", "TAG", "Ljava/lang/String;", "RESULT_KEY", "IS_CHAT_BOT_INVITED", "CHAT_BOT_INVITE", "CHAT_BOT_LEAVE", "EXTRA_CHAT_BOT_PROFILE_ID", "EXTRA_PROFILE_NAME", "EXTRA_PROFILE_URL", "EXTRA_CHAT_ID", "EXTRA_CHAT_BOT_ID", "EXTRA_CHAT_BOT_IS_ALREADY_ADDED", "CHAT_BOT_GUIDE_ENTRY_REFERRER", "ENTRY_BY_SIDE_MENU", "ENTRY_BY_TOOL_BAR", "AI_CHATBOT_SETTING_URL", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C0842q a(long chatBotProfileId, String profileName, String profileUrl, long chatId, String chatBotId, boolean isAlreadyAdded, String entryForTrack) {
            Intrinsics.j(profileName, "profileName");
            Intrinsics.j(profileUrl, "profileUrl");
            Intrinsics.j(chatBotId, "chatBotId");
            Intrinsics.j(entryForTrack, "entryForTrack");
            C0842q c0842q = new C0842q();
            Bundle bundle = new Bundle();
            bundle.putLong("chatBotProfileId", chatBotProfileId);
            bundle.putString("profileName", profileName);
            bundle.putString("profileUrl", profileUrl);
            bundle.putLong("chatId", chatId);
            bundle.putString("chatBotId", chatBotId);
            bundle.putBoolean("chatBotIsAlreadyAdded", isAlreadyAdded);
            bundle.putString("chatBotGuideEntryReferrer", entryForTrack);
            c0842q.setArguments(bundle);
            return c0842q;
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: Oo.q$b, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ChatBotGuideFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatbot.guide.ChatBotGuideFragment$observeEvents$1", f = "ChatBotGuideFragment.kt", l = {232}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: renamed from: Oo.q$b$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: ChatBotGuideFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.chatbot.guide.ChatBotGuideFragment$observeEvents$1$1", f = "ChatBotGuideFragment.kt", l = {}, m = "invokeSuspend")
        public static final class C0090a extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public final /* synthetic */ C0842q E;

            /* JADX INFO: renamed from: Oo.q$b$a$a, reason: from Kotlin metadata and collision with other inner class name */
            /* JADX INFO: compiled from: ChatBotGuideFragment.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "com.kakao.talk.chatbot.guide.ChatBotGuideFragment$observeEvents$1$1$1", f = "ChatBotGuideFragment.kt", l = {234}, m = "invokeSuspend")
            public static final class C0091a extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
                public int C;
                public final /* synthetic */ C0842q D;

                /* JADX INFO: renamed from: Oo.q$b$a$a$a */
                /* JADX INFO: compiled from: ChatBotGuideFragment.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class a<T> implements uy0.h {
                    public final /* synthetic */ C0842q C;

                    public a(C0842q c0842q) {
                        this.C = c0842q;
                    }

                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(AiChatBotGuideUiModel aiChatBotGuideUiModel, Continuation<? super Unit> continuation) {
                        this.C.l6().g.setText(aiChatBotGuideUiModel.getChatBotGuide());
                        this.C.l6().b.setText(aiChatBotGuideUiModel.getChatBotDescription());
                        if (!StringsKt__StringsKt.z0(aiChatBotGuideUiModel.getChatBotCorporateName())) {
                            TextView textView = this.C.l6().h;
                            Intrinsics.i(textView, "corporateName");
                            s50.h.o(textView);
                            this.C.l6().h.setText(aiChatBotGuideUiModel.getChatBotCorporateName());
                        }
                        this.C.L4(true);
                        this.C.M4(false);
                        this.C.R4(false);
                        return Unit.a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0091a(C0842q c0842q, Continuation<? super C0091a> continuation) {
                    super(2, continuation);
                    this.D = c0842q;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0091a(this.D, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object objF = rx0.a.f();
                    int i = this.C;
                    if (i == 0) {
                        ResultKt.b(obj);
                        uy0.g<AiChatBotGuideUiModel> gVarG2 = this.D.m6().g2();
                        a aVar = new a(this.D);
                        this.C = 1;
                        if (gVarG2.collect(aVar, this) == objF) {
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

            /* JADX INFO: renamed from: Oo.q$b$a$b, reason: from Kotlin metadata and collision with other inner class name */
            /* JADX INFO: compiled from: ChatBotGuideFragment.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "com.kakao.talk.chatbot.guide.ChatBotGuideFragment$observeEvents$1$1$2", f = "ChatBotGuideFragment.kt", l = {250}, m = "invokeSuspend")
            public static final class C0092b extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
                public int C;
                public final /* synthetic */ C0842q D;

                /* JADX INFO: renamed from: Oo.q$b$a$b$a */
                /* JADX INFO: compiled from: ChatBotGuideFragment.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class a<T> implements uy0.h {
                    public final /* synthetic */ C0842q C;

                    public a(C0842q c0842q) {
                        this.C = c0842q;
                    }

                    public static final Unit e(C0842q c0842q, View view) {
                        Intrinsics.j(view, "it");
                        c0842q.x6();
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Object emit(String str, Continuation<? super Unit> continuation) {
                        this.C.L4(false);
                        this.C.M4(true);
                        this.C.R4(true);
                        final C0842q c0842q = this.C;
                        c0842q.P4(str, new Function1() { // from class: Oo.r
                            public final Object invoke(Object obj) {
                                return C0842q.M.C0090a.C0092b.a.e(c0842q, (View) obj);
                            }
                        });
                        return Unit.a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0092b(C0842q c0842q, Continuation<? super C0092b> continuation) {
                    super(2, continuation);
                    this.D = c0842q;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0092b(this.D, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object objF = rx0.a.f();
                    int i = this.C;
                    if (i == 0) {
                        ResultKt.b(obj);
                        uy0.g<String> gVarH2 = this.D.m6().h2();
                        a aVar = new a(this.D);
                        this.C = 1;
                        if (gVarH2.collect(aVar, this) == objF) {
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

            /* JADX INFO: renamed from: Oo.q$b$a$c, reason: from Kotlin metadata and collision with other inner class name */
            /* JADX INFO: compiled from: ChatBotGuideFragment.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "com.kakao.talk.chatbot.guide.ChatBotGuideFragment$observeEvents$1$1$3", f = "ChatBotGuideFragment.kt", l = {263}, m = "invokeSuspend")
            public static final class C0093c extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
                public int C;
                public final /* synthetic */ C0842q D;

                /* JADX INFO: renamed from: Oo.q$b$a$c$a */
                /* JADX INFO: compiled from: ChatBotGuideFragment.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class a<T> implements uy0.h {
                    public static final a<T> C = new a<>();

                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(String str, Continuation<? super Unit> continuation) {
                        if (!StringsKt__StringsKt.z0(str)) {
                            C3093Z.h(str, 0, null, 6, null);
                        }
                        return Unit.a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0093c(C0842q c0842q, Continuation<? super C0093c> continuation) {
                    super(2, continuation);
                    this.D = c0842q;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0093c(this.D, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object objF = rx0.a.f();
                    int i = this.C;
                    if (i == 0) {
                        ResultKt.b(obj);
                        uy0.g<String> gVarJ2 = this.D.m6().j2();
                        uy0.h hVar = a.C;
                        this.C = 1;
                        if (gVarJ2.collect(hVar, this) == objF) {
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

            /* JADX INFO: renamed from: Oo.q$b$a$d, reason: from Kotlin metadata and collision with other inner class name */
            /* JADX INFO: compiled from: ChatBotGuideFragment.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "com.kakao.talk.chatbot.guide.ChatBotGuideFragment$observeEvents$1$1$4", f = "ChatBotGuideFragment.kt", l = {271}, m = "invokeSuspend")
            public static final class C0094d extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
                public int C;
                public final /* synthetic */ C0842q D;

                /* JADX INFO: renamed from: Oo.q$b$a$d$a */
                /* JADX INFO: compiled from: ChatBotGuideFragment.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class a<T> implements uy0.h {
                    public final /* synthetic */ C0842q C;

                    public a(C0842q c0842q) {
                        this.C = c0842q;
                    }

                    public final Object a(boolean z, Continuation<? super Unit> continuation) {
                        C3174n.a5(this.C, z, false, 2, null);
                        return Unit.a;
                    }

                    public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                        return a(((Boolean) obj).booleanValue(), continuation);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0094d(C0842q c0842q, Continuation<? super C0094d> continuation) {
                    super(2, continuation);
                    this.D = c0842q;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0094d(this.D, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object objF = rx0.a.f();
                    int i = this.C;
                    if (i == 0) {
                        ResultKt.b(obj);
                        uy0.g<Boolean> gVarA = this.D.m6().a();
                        a aVar = new a(this.D);
                        this.C = 1;
                        if (gVarA.collect(aVar, this) == objF) {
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

            /* JADX INFO: renamed from: Oo.q$b$a$e, reason: from Kotlin metadata and collision with other inner class name */
            /* JADX INFO: compiled from: ChatBotGuideFragment.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "com.kakao.talk.chatbot.guide.ChatBotGuideFragment$observeEvents$1$1$5", f = "ChatBotGuideFragment.kt", l = {277}, m = "invokeSuspend")
            public static final class C0095e extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
                public int C;
                public final /* synthetic */ C0842q D;

                /* JADX INFO: renamed from: Oo.q$b$a$e$a */
                /* JADX INFO: compiled from: ChatBotGuideFragment.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class a<T> implements uy0.h {
                    public final /* synthetic */ C0842q C;

                    /* JADX INFO: renamed from: Oo.q$b$a$e$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: ChatBotGuideFragment.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    public /* synthetic */ class C0096a {
                        public static final /* synthetic */ int[] a;

                        static {
                            int[] iArr = new int[EnumC0845s.values().length];
                            try {
                                iArr[EnumC0845s.ERROR_RETRY.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            try {
                                iArr[EnumC0845s.EMPTY_GUIDE.ordinal()] = 2;
                            } catch (NoSuchFieldError unused2) {
                            }
                            try {
                                iArr[EnumC0845s.SUCCESS.ordinal()] = 3;
                            } catch (NoSuchFieldError unused3) {
                            }
                            a = iArr;
                        }
                    }

                    public a(C0842q c0842q) {
                        this.C = c0842q;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(EnumC0845s enumC0845s, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                        int i = C0096a.a[enumC0845s.ordinal()];
                        if (i == 1) {
                            this.C.R4(true);
                            NestedScrollView nestedScrollView = this.C.l6().k;
                            Intrinsics.i(nestedScrollView, "guideParentView");
                            s50.h.o(nestedScrollView);
                            ConstraintLayout constraintLayout = this.C.l6().i;
                            Intrinsics.i(constraintLayout, "emptyGuideText");
                            s50.h.e(constraintLayout);
                        } else if (i == 2) {
                            this.C.L4(true);
                            NestedScrollView nestedScrollView2 = this.C.l6().k;
                            Intrinsics.i(nestedScrollView2, "guideParentView");
                            s50.h.e(nestedScrollView2);
                            ConstraintLayout constraintLayout2 = this.C.l6().i;
                            Intrinsics.i(constraintLayout2, "emptyGuideText");
                            s50.h.o(constraintLayout2);
                        } else {
                            if (i != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            NestedScrollView nestedScrollView3 = this.C.l6().k;
                            Intrinsics.i(nestedScrollView3, "guideParentView");
                            s50.h.o(nestedScrollView3);
                            ConstraintLayout constraintLayout3 = this.C.l6().i;
                            Intrinsics.i(constraintLayout3, "emptyGuideText");
                            s50.h.e(constraintLayout3);
                        }
                        return Unit.a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0095e(C0842q c0842q, Continuation<? super C0095e> continuation) {
                    super(2, continuation);
                    this.D = c0842q;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0095e(this.D, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object objF = rx0.a.f();
                    int i = this.C;
                    if (i == 0) {
                        ResultKt.b(obj);
                        uy0.g<EnumC0845s> gVarI2 = this.D.m6().i2();
                        a aVar = new a(this.D);
                        this.C = 1;
                        if (gVarI2.collect(aVar, this) == objF) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0090a(C0842q c0842q, Continuation<? super C0090a> continuation) {
                super(2, continuation);
                this.E = c0842q;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0090a c0090a = new C0090a(this.E, continuation);
                c0090a.D = obj;
                return c0090a;
            }

            public final Object invokeSuspend(Object obj) {
                a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                ry0.M m = (ry0.M) this.D;
                i.d(m, (CoroutineContext) null, (O) null, new C0091a(this.E, null), 3, (Object) null);
                i.d(m, (CoroutineContext) null, (O) null, new C0092b(this.E, null), 3, (Object) null);
                i.d(m, (CoroutineContext) null, (O) null, new C0093c(this.E, null), 3, (Object) null);
                i.d(m, (CoroutineContext) null, (O) null, new C0094d(this.E, null), 3, (Object) null);
                i.d(m, (CoroutineContext) null, (O) null, new C0095e(this.E, null), 3, (Object) null);
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        public M(Continuation<? super M> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0842q.this.new M(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                C0842q c0842q = C0842q.this;
                s.b bVar = s.b.STARTED;
                C0090a c0090a = new C0090a(c0842q, null);
                this.C = 1;
                if (U.b(c0842q, bVar, c0090a, this) == objF) {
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

    /* JADX INFO: renamed from: Oo.q$c, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatBotGuideFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatbot.guide.ChatBotGuideFragment$onViewCreated$1$1", f = "ChatBotGuideFragment.kt", l = {}, m = "invokeSuspend")
    public static final class C0843c extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        public C0843c(Continuation<? super C0843c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0842q.this.new C0843c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            C0842q c0842q = C0842q.this;
            ConstraintLayout root = c0842q.l6().getRoot();
            Intrinsics.i(root, "getRoot(...)");
            c0842q.S3(root);
            C0842q.this.U4(false);
            C0842q.this.y6();
            C3174n.a5(C0842q.this, true, false, 2, null);
            C0842q.this.L4(false);
            C0842q.this.M4(false);
            C0842q.this.x6();
            C0842q.this.t6();
            C0842q.this.d6();
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Oo.q$d */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class d extends Lambda implements Function0<Fragment> {
        public final /* synthetic */ Fragment C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Fragment fragment) {
            super(0);
            this.C = fragment;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Fragment m4invoke() {
            return this.C;
        }
    }

    /* JADX INFO: renamed from: Oo.q$e */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/lifecycle/n0;", "invoke", "()Landroidx/lifecycle/n0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class e extends Lambda implements Function0<n0> {
        public final /* synthetic */ Function0 C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Function0 function0) {
            super(0);
            this.C = function0;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final n0 m5invoke() {
            return (n0) this.C.invoke();
        }
    }

    /* JADX INFO: renamed from: Oo.q$f */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/lifecycle/m0;", "invoke", "()Landroidx/lifecycle/m0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class f extends Lambda implements Function0<m0> {
        public final /* synthetic */ Lazy C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Lazy lazy) {
            super(0);
            this.C = lazy;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final m0 m6invoke() {
            return androidx.fragment.app.U.a(this.C).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: Oo.q$g */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "LL3/a;", "invoke", "()LL3/a;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class g extends Lambda implements Function0<L3.a> {
        public final /* synthetic */ Function0 C;
        public final /* synthetic */ Lazy D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Function0 function0, Lazy lazy) {
            super(0);
            this.C = function0;
            this.D = lazy;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final L3.a m7invoke() {
            L3.a aVar;
            Function0 function0 = this.C;
            if (function0 != null && (aVar = (L3.a) function0.invoke()) != null) {
                return aVar;
            }
            p pVarA = androidx.fragment.app.U.a(this.D);
            p pVar = pVarA instanceof p ? pVarA : null;
            return pVar != null ? pVar.getDefaultViewModelCreationExtras() : a.a.b;
        }
    }

    /* JADX INFO: renamed from: Oo.q$h */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/lifecycle/l0$c;", "invoke", "()Landroidx/lifecycle/l0$c;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class h extends Lambda implements Function0<l0.c> {
        public final /* synthetic */ Fragment C;
        public final /* synthetic */ Lazy D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Fragment fragment, Lazy lazy) {
            super(0);
            this.C = fragment;
            this.D = lazy;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final l0.c m8invoke() {
            l0.c defaultViewModelProviderFactory;
            p pVarA = androidx.fragment.app.U.a(this.D);
            p pVar = pVarA instanceof p ? pVarA : null;
            return (pVar == null || (defaultViewModelProviderFactory = pVar.getDefaultViewModelProviderFactory()) == null) ? this.C.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
        }
    }

    public C0842q() {
        Lazy lazyA = LazyKt__LazyJVMKt.a(LazyThreadSafetyMode.NONE, new e(new d(this)));
        this.chatBotGuideViewModel = androidx.fragment.app.U.b(this, Reflection.c(C0846t.class), new f(lazyA), new g(null, lazyA), new h(this, lazyA));
        this.chatBotProfileId = LazyKt__LazyJVMKt.b(new Function0() { // from class: Oo.a
            public final Object invoke() {
                return Long.valueOf(C0842q.Y5(this.C));
            }
        });
        this.chatBotProfileName = LazyKt__LazyJVMKt.b(new Function0() { // from class: Oo.h
            public final Object invoke() {
                return C0842q.Z5(this.C);
            }
        });
        this.chatBotProfileUrl = LazyKt__LazyJVMKt.b(new Function0() { // from class: Oo.i
            public final Object invoke() {
                return C0842q.a6(this.C);
            }
        });
        this.chatId = LazyKt__LazyJVMKt.b(new Function0() { // from class: Oo.j
            public final Object invoke() {
                return Long.valueOf(C0842q.b6(this.C));
            }
        });
        this.chatBotId = LazyKt__LazyJVMKt.b(new Function0() { // from class: Oo.k
            public final Object invoke() {
                return C0842q.X5(this.C);
            }
        });
        this.isAlreadyAdded = LazyKt__LazyJVMKt.b(new Function0() { // from class: Oo.l
            public final Object invoke() {
                return Boolean.valueOf(C0842q.w6(this.C));
            }
        });
        this.entryForTrack = LazyKt__LazyJVMKt.b(new Function0() { // from class: Oo.m
            public final Object invoke() {
                return C0842q.c6(this.C);
            }
        });
    }

    public static final String X5(C0842q c0842q) {
        String string = c0842q.requireArguments().getString("chatBotId");
        return string == null ? "" : string;
    }

    public static final long Y5(C0842q c0842q) {
        return c0842q.requireArguments().getLong("chatBotProfileId");
    }

    public static final String Z5(C0842q c0842q) {
        String string = c0842q.requireArguments().getString("profileName");
        return string == null ? "" : string;
    }

    public static final String a6(C0842q c0842q) {
        String string = c0842q.requireArguments().getString("profileUrl");
        return string == null ? "" : string;
    }

    public static final long b6(C0842q c0842q) {
        return c0842q.requireArguments().getLong("chatId", -1L);
    }

    public static final String c6(C0842q c0842q) {
        String string = c0842q.requireArguments().getString("chatBotGuideEntryReferrer");
        return string == null ? "" : string;
    }

    public static final void e6(C0842q c0842q, View view) {
        Context context;
        if (!b.a(500L) || (context = c0842q.getContext()) == null) {
            return;
        }
        EnumC1925a.A071.action(11).e("pfid", String.valueOf(c0842q.o6())).h();
        c0842q.startActivity(x.f(context, String.valueOf(c0842q.o6()), (Uri) null, false, (String) null, (Long) null, (Boolean) null, 124, (Object) null));
    }

    public static final void f6(C0842q c0842q, View view) {
        if (b.a(500L)) {
            EnumC1925a.A071.action(7).e("pfid", String.valueOf(c0842q.o6())).h();
            c0842q.A6(String.valueOf(c0842q.r6()), c0842q.n6());
        }
    }

    public static final void g6(final C0842q c0842q, View view) {
        String strS6 = c0842q.s6();
        if (Intrinsics.e(strS6, "entryBySideMenu")) {
            EnumC1925a.A071.action(12).e("pfid", String.valueOf(c0842q.o6())).h();
        } else if (Intrinsics.e(strS6, "entryByToolBar")) {
            EnumC1925a.C002.action(399).e("pfid", String.valueOf(c0842q.o6())).h();
        }
        c0842q.m6().l2(c0842q.o6(), c0842q.r6(), new Function0() { // from class: Oo.f
            public final Object invoke() {
                return C0842q.h6(this.C);
            }
        });
    }

    public static final Unit h6(C0842q c0842q) {
        c0842q.getParentFragmentManager().J1("chatBotGuideResultKey", c.b(new Pair[]{TuplesKt.a("isChatBotInvited", "chatBotLeave")}));
        c0842q.dismiss();
        return Unit.a;
    }

    public static final void i6(final C0842q c0842q, View view) {
        String strS6 = c0842q.s6();
        if (Intrinsics.e(strS6, "entryBySideMenu")) {
            EnumC1925a.A071.action(9).e("pfid", String.valueOf(c0842q.o6())).h();
        } else if (Intrinsics.e(strS6, "entryByToolBar")) {
            EnumC1925a.C002.action(398).e("pfid", String.valueOf(c0842q.o6())).h();
        }
        c0842q.m6().k2(String.valueOf(c0842q.o6()), c0842q.r6(), new Function0() { // from class: Oo.g
            public final Object invoke() {
                return C0842q.j6(this.C);
            }
        });
    }

    public static final Unit j6(C0842q c0842q) {
        c0842q.getParentFragmentManager().J1("chatBotGuideResultKey", c.b(new Pair[]{TuplesKt.a("isChatBotInvited", "chatBotInvite")}));
        c0842q.dismiss();
        return Unit.a;
    }

    public static final View k6(C2123e1 c2123e1) {
        ConstraintLayout root = c2123e1.getRoot();
        Intrinsics.i(root, "getRoot(...)");
        return root;
    }

    private final long r6() {
        return ((Number) this.chatId.getValue()).longValue();
    }

    public static final L0 u6(View view, L0 l0) {
        Intrinsics.j(view, "view");
        Intrinsics.j(l0, "insets");
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), S2.L0.a(l0).d);
        return l0;
    }

    public static final boolean w6(C0842q c0842q) {
        return c0842q.requireArguments().getBoolean("chatBotIsAlreadyAdded", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y6() {
        i.d(C.a(this), (CoroutineContext) null, (O) null, new M(null), 3, (Object) null);
    }

    public static final Unit z6(C0842q c0842q) {
        B viewLifecycleOwner = c0842q.getViewLifecycleOwner();
        Intrinsics.i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        i.d(C.a(viewLifecycleOwner), (CoroutineContext) null, (O) null, c0842q.new C0843c(null), 3, (Object) null);
        return Unit.a;
    }

    public final void A6(String chatId, String chatBotProfileId) {
        Context context = getContext();
        if (context != null) {
            Uri uri = Uri.parse(x2);
            Intrinsics.i(uri, "parse(...)");
            Uri uriW5 = W5(uri, w.n(new Pair[]{TuplesKt.a("chatId", chatId), TuplesKt.a("botId", chatBotProfileId)}));
            WebViewModuleFacade webViewModuleFacadeQ = t.Q();
            String string = uriW5.toString();
            Intrinsics.i(string, "toString(...)");
            String publicUrlUserAgent = t.Q().getPublicUrlUserAgent(uriW5);
            if (publicUrlUserAgent == null) {
                publicUrlUserAgent = "";
            }
            startActivity(webViewModuleFacadeQ.getPublicWebIntent(context, string, publicUrlUserAgent));
        }
    }

    public final Uri W5(Uri uri, Map<String, String> map) {
        Uri.Builder builderBuildUpon = uri.buildUpon();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        Uri uriBuild = builderBuildUpon.build();
        Intrinsics.i(uriBuild, "build(...)");
        return uriBuild;
    }

    public final void d6() {
        if (StringsKt__StringsKt.z0(p6())) {
            TextView textView = l6().c;
            Intrinsics.i(textView, "botName");
            s50.h.e(textView);
            ProfileView profileView = l6().d;
            Intrinsics.i(profileView, "botProfile");
            s50.h.e(profileView);
            TextView textView2 = l6().b;
            Intrinsics.i(textView2, "botComment");
            s50.h.e(textView2);
            return;
        }
        l6().c.setText(p6());
        l6().d.load(q6());
        l6().e.setOnClickListener(new View.OnClickListener() { // from class: Oo.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0842q.e6(this.C, view);
            }
        });
        final C2123e1 c2123e1C = C2123e1.c(getLayoutInflater());
        Intrinsics.i(c2123e1C, "inflate(...)");
        if (r6() <= 0) {
            RoundConstraintLayout roundConstraintLayout = l6().j;
            Intrinsics.i(roundConstraintLayout, "guideLayout");
            s50.h.k(roundConstraintLayout, (Integer) null, (Integer) null, (Integer) null, Integer.valueOf((int) (20 * Resources.getSystem().getDisplayMetrics().density)), 7, (Object) null);
            return;
        }
        if (v6()) {
            if (n6().length() > 0) {
                MaterialButton materialButton = l6().f;
                Intrinsics.i(materialButton, "botSettingButton");
                s50.h.o(materialButton);
                l6().f.setOnClickListener(new View.OnClickListener() { // from class: Oo.p
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C0842q.f6(this.C, view);
                    }
                });
            } else {
                MaterialButton materialButton2 = l6().f;
                Intrinsics.i(materialButton2, "botSettingButton");
                s50.h.e(materialButton2);
            }
            c2123e1C.b.setText(getString(2132017770));
            c2123e1C.b.setOnClickListener(new View.OnClickListener() { // from class: Oo.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C0842q.g6(this.C, view);
                }
            });
        } else {
            c2123e1C.b.setOnClickListener(new View.OnClickListener() { // from class: Oo.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C0842q.i6(this.C, view);
                }
            });
        }
        Q3(new Function0() { // from class: Oo.d
            public final Object invoke() {
                return C0842q.k6(c2123e1C);
            }
        });
    }

    public final C2072b4 l6() {
        C2072b4 c2072b4 = this._binding;
        Intrinsics.g(c2072b4);
        return c2072b4;
    }

    public final C0846t m6() {
        return (C0846t) this.chatBotGuideViewModel.getValue();
    }

    public final String n6() {
        return (String) this.chatBotId.getValue();
    }

    public final long o6() {
        return ((Number) this.chatBotProfileId.getValue()).longValue();
    }

    @Override // ry0.C3174n
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.j(inflater, "inflater");
        this._binding = C2072b4.c(inflater);
        return super.onCreateView(inflater, container, savedInstanceState);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // ry0.C3174n
    public void onViewCreated(View view, Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Intrinsics.j(view, "view");
        super.onViewCreated(view, savedInstanceState);
        W4(new Function0() { // from class: Oo.n
            public final Object invoke() {
                return C0842q.z6(this.C);
            }
        });
    }

    public final String p6() {
        return (String) this.chatBotProfileName.getValue();
    }

    public final String q6() {
        return (String) this.chatBotProfileUrl.getValue();
    }

    public final String s6() {
        return (String) this.entryForTrack.getValue();
    }

    public final void t6() {
        i0.H0(l6().getRoot(), new S2.O() { // from class: Oo.e
            public final L0 a(View view, L0 l0) {
                return C0842q.u6(view, l0);
            }
        });
    }

    public final boolean v6() {
        return ((Boolean) this.isAlreadyAdded.getValue()).booleanValue();
    }

    public final void x6() {
        C3174n.a5(this, true, false, 2, null);
        L4(false);
        M4(false);
        m6().m2(o6());
    }
}
