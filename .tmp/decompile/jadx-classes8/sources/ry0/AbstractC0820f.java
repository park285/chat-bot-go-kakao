package ry0;

import Bh.f;
import Cy0.a;
import Cy0.g;
import Dr.a;
import EK.k;
import EU.l;
import IZ.V1;
import W40.d;
import an.C1579a;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.B;
import androidx.lifecycle.C;
import androidx.lifecycle.o0;
import androidx.lifecycle.v;
import bU.E;
import com.kakao.talk.bubble.alimtalk.model.AlimtalkAttachment;
import com.kakao.talk.bubble.alimtalk.model.AlimtalkInfo;
import com.kakao.talk.bubble.leverage.model.component.AlimtalkHeader;
import com.kakao.talk.bubble.leverage.model.component.Button;
import com.kakao.talk.bubble.leverage.model.component.ButtonType;
import com.kakao.talk.bubble.leverage.model.component.Link;
import com.kakao.talk.db.model.Friend;
import com.kakao.talk.db.model.chatlog.c;
import com.kakao.talk.model.kakaolink.b;
import com.kakao.talk.plusfriend.model.AuthInfo;
import com.kakao.talk.plusfriend.util.PlusFriendProfileResult;
import com.kakao.talk.plusfriend.view.y;
import com.kakao.talk.util.IntentUtils;
import com.kakao.talk.util.KLinkify;
import eA.C1938i;
import iq.EnumC2825b;
import iy0.s;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.w;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import mf.O3;
import org.json.JSONException;
import org.json.JSONObject;
import ry0.AbstractC0820f;
import ry0.C2730t;
import ry0.C3093Z;
import ry0.C3230H;
import ry0.O;
import ry0.d0;
import ry0.i;

/* JADX INFO: renamed from: Om.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AlimtalkViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \u0084\u00012\u00020\u0001:\u0001TB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0003\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0011H\u0082@¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b$\u0010#J\u000f\u0010%\u001a\u00020\nH\u0002¢\u0006\u0004\b%\u0010&J)\u0010-\u001a\u00020+2\u0006\u0010(\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J)\u0010/\u001a\u00020\n2\u0006\u0010(\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b/\u00100J\u001f\u00101\u001a\u00020\n2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020+H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020+H\u0016¢\u0006\u0004\b5\u00104J\u0017\u00108\u001a\u00020\n2\u0006\u00107\u001a\u000206H&¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\n2\u0006\u00107\u001a\u000206H&¢\u0006\u0004\b:\u00109J\u001f\u0010?\u001a\u00020\n2\u0006\u0010<\u001a\u00020;2\b\u0010>\u001a\u0004\u0018\u00010=¢\u0006\u0004\b?\u0010@J\u001f\u0010A\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\bA\u0010BJ!\u0010C\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\bC\u0010DJ\u0015\u0010G\u001a\u00020+2\u0006\u0010F\u001a\u00020E¢\u0006\u0004\bG\u0010HJ\u0015\u0010K\u001a\u00020\n2\u0006\u0010J\u001a\u00020I¢\u0006\u0004\bK\u0010LJ\u001d\u0010O\u001a\u00020\n2\u0006\u0010M\u001a\u00020)2\u0006\u0010N\u001a\u00020)¢\u0006\u0004\bO\u0010PJ\u0019\u0010R\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010QH\u0016¢\u0006\u0004\bR\u0010SR\"\u0010\u0003\u001a\u00020\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\"\u0010g\u001a\u00020`8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\"\u0010<\u001a\u00020;8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR$\u0010>\u001a\u0004\u0018\u00010=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR$\u0010{\u001a\u0004\u0018\u00010t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR\u0014\u0010\u007f\u001a\u00020|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u0015\u0010\u0083\u0001\u001a\u00030\u0080\u00018F¢\u0006\b\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001¨\u0006\u0085\u0001"}, d2 = {"LOm/f;", "", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkAttachment;", "attachment", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkAttachment;)V", "Landroid/view/View;", "view", "", "H", "(Landroid/view/View;)V", "Lcom/kakao/talk/bubble/leverage/model/component/Button;", "button", "U", "(Landroid/view/View;Lcom/kakao/talk/bubble/leverage/model/component/Button;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kakao/talk/db/model/Friend;", "B", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "friendToAdd", "Lcom/kakao/talk/plusfriend/util/PlusFriendProfileResult;", "A", "(Lcom/kakao/talk/db/model/Friend;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "result", "", "channelId", "Lcom/kakao/talk/bubble/leverage/model/component/ButtonType;", "buttonType", "C", "(Lcom/kakao/talk/plusfriend/util/PlusFriendProfileResult;JLcom/kakao/talk/bubble/leverage/model/component/ButtonType;Landroid/content/Context;)V", "z", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "profileId", "S", "(JLandroid/content/Context;)V", "l", "V", "()V", "Lcom/kakao/talk/bubble/leverage/model/component/Link;", "link", "", "url", "", "isExternalUrl", "F", "(Lcom/kakao/talk/bubble/leverage/model/component/Link;Ljava/lang/String;Z)Z", "y", "(Lcom/kakao/talk/bubble/leverage/model/component/Link;Ljava/lang/String;Z)V", "E", "(Lcom/kakao/talk/bubble/leverage/model/component/Link;Ljava/lang/String;)V", "x", "()Z", "w", "Landroid/view/ViewGroup;", "layout", "n", "(Landroid/view/ViewGroup;)V", "W", "Lhp/t;", "chatRoom", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "M", "(Lhp/t;Lcom/kakao/talk/db/model/chatlog/c;)V", "J", "(Landroid/view/View;Lcom/kakao/talk/bubble/leverage/model/component/Button;)V", "O", "(Landroid/view/View;Lcom/kakao/talk/bubble/leverage/model/component/Link;)V", "Landroid/net/Uri;", "uri", "R", "(Landroid/net/Uri;)Z", "Ljava/lang/Runnable;", "success", "I", "(Ljava/lang/Runnable;)V", "clickUrl", "clickPos", "G", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/widget/TextView;", "o", "(Landroid/widget/TextView;)V", "a", "Landroid/content/Context;", "t", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "b", "Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkAttachment;", "q", "()Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkAttachment;", "L", "(Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkAttachment;)V", "Landroid/view/LayoutInflater;", "c", "Landroid/view/LayoutInflater;", "u", "()Landroid/view/LayoutInflater;", "setInflater", "(Landroid/view/LayoutInflater;)V", "inflater", "d", "Lhp/t;", "s", "()Lhp/t;", "N", "(Lhp/t;)V", "e", "Lcom/kakao/talk/db/model/chatlog/c;", "r", "()Lcom/kakao/talk/db/model/chatlog/c;", "setChatLog", "(Lcom/kakao/talk/db/model/chatlog/c;)V", "Landroid/view/View$OnLongClickListener;", "f", "Landroid/view/View$OnLongClickListener;", "v", "()Landroid/view/View$OnLongClickListener;", "Q", "(Landroid/view/View$OnLongClickListener;)V", "longClickListener", "LCy0/a;", "g", "LCy0/a;", "addChannelMutex", "Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkInfo;", "p", "()Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkInfo;", "alimtalkInfo", "h", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC0820f {
    public static final int i = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public AlimtalkAttachment attachment;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public LayoutInflater inflater;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public C2730t chatRoom;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public c chatLog;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public View.OnLongClickListener longClickListener;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final a addChannelMutex;

    /* JADX INFO: renamed from: Om.f$b, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: AlimtalkViewItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.bubble.alimtalk.view.AlimtalkViewItem$addChannelDirectly$1", f = "AlimtalkViewItem.kt", l = {238}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ Context D;
        public final /* synthetic */ long E;
        public final /* synthetic */ Map<String, String> F;
        public final /* synthetic */ AbstractC0820f G;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(Context context, long j, Map<String, String> map, AbstractC0820f abstractC0820f, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = context;
            this.E = j;
            this.F = map;
            this.G = abstractC0820f;
        }

        public static final void b(AbstractC0820f abstractC0820f) {
            abstractC0820f.V();
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(this.D, this.E, this.F, this.G, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objT;
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                C3230H.E(this.D, false, null, null, null, 30, null);
                E e = E.a;
                Context context = this.D;
                final AbstractC0820f abstractC0820f = this.G;
                Runnable runnable = new Runnable() { // from class: Om.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC0820f.M.b(abstractC0820f);
                    }
                };
                long j = this.E;
                Map<String, String> map = this.F;
                this.C = 1;
                objT = e.t(context, runnable, j, map, this);
                if (objT == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                objT = obj;
            }
            Result result = (Result) objT;
            if (result != null) {
                Object objJ = result.j();
                AbstractC0820f abstractC0820f2 = this.G;
                Context context2 = this.D;
                if (Result.h(objJ)) {
                    ((Boolean) objJ).getClass();
                    abstractC0820f2.V();
                    C3093Z.g(2132018672, 0, context2, 0L, 10, null);
                }
                AbstractC0820f abstractC0820f3 = this.G;
                Context context3 = this.D;
                if (Result.e(objJ) != null) {
                    abstractC0820f3.V();
                    C3093Z.g(2132019104, 0, context3, 0L, 10, null);
                }
                Result.a(objJ);
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Om.f$c, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: AlimtalkViewItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "Lcom/kakao/talk/db/model/Friend;", "<anonymous>", "(Lry0/M;)Lcom/kakao/talk/db/model/Friend;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.bubble.alimtalk.view.AlimtalkViewItem$loadChannelFriend$2", f = "AlimtalkViewItem.kt", l = {}, m = "invokeSuspend")
    public static final class C0821c extends SuspendLambda implements Function2<ry0.M, Continuation<? super Friend>, Object> {
        public int C;

        public C0821c(Continuation<? super C0821c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC0820f.this.new C0821c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            return AbstractC0820f.this.s().i0();
        }

        public final Object invoke(ry0.M m, Continuation<? super Friend> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Om.f$d, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: AlimtalkViewItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "Lcom/kakao/talk/plusfriend/util/PlusFriendProfileResult;", "<anonymous>", "(Lry0/M;)Lcom/kakao/talk/plusfriend/util/PlusFriendProfileResult;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.bubble.alimtalk.view.AlimtalkViewItem$loadChannelProfile$2", f = "AlimtalkViewItem.kt", l = {163}, m = "invokeSuspend")
    public static final class C0822d extends SuspendLambda implements Function2<ry0.M, Continuation<? super PlusFriendProfileResult>, Object> {
        public int C;
        public final /* synthetic */ Friend D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0822d(Friend friend, Continuation<? super C0822d> continuation) {
            super(2, continuation);
            this.D = friend;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0822d(this.D, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                return obj;
            }
            ResultKt.b(obj);
            l lVar = l.a;
            String strValueOf = String.valueOf(this.D.getId());
            this.C = 1;
            Object objT = l.t(lVar, (Friend) null, strValueOf, (String) null, (String) null, "add_friend", this, 13, (Object) null);
            return objT == objF ? objF : objT;
        }

        public final Object invoke(ry0.M m, Continuation<? super PlusFriendProfileResult> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Om.f$e */
    /* JADX INFO: compiled from: AlimtalkViewItem.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.bubble.alimtalk.view.AlimtalkViewItem", f = "AlimtalkViewItem.kt", l = {136}, m = "loadChannelToAdd")
    public static final class e extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return AbstractC0820f.this.B(null, this);
        }
    }

    /* JADX INFO: renamed from: Om.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AlimtalkViewItem.kt */
    @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR$\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0015\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u001a\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001b\u0010\u0014¨\u0006\u001d"}, d2 = {"Om/f$f", "Lcom/kakao/talk/model/kakaolink/b$c;", "Lorg/json/JSONObject;", "b", "()Lorg/json/JSONObject;", "Lcom/kakao/talk/model/kakaolink/b$i;", "a", "Lcom/kakao/talk/model/kakaolink/b$i;", "getType", "()Lcom/kakao/talk/model/kakaolink/b$i;", "type", "", "Lcom/kakao/talk/model/kakaolink/b$d;", "[Lcom/kakao/talk/model/kakaolink/b$d;", "c", "()[Lcom/kakao/talk/model/kakaolink/b$d;", "actionInfos", "", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "url", "", "d", "Z", "()Z", "isAuth", "e", "dlgMsg", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0089f implements b.c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final b.i type;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final b.d[] actionInfos;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final String url;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final boolean isAuth;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final String dlgMsg;

        public C0089f(Link link, String str) {
            this.type = b.i.Companion.a(link.getLat());
            this.url = str;
            this.isAuth = link.h();
        }

        public JSONObject b() throws JSONException {
            return null;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public b.d[] getActionInfos() {
            return this.actionInfos;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public boolean getIsAuth() {
            return this.isAuth;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public String getDlgMsg() {
            return this.dlgMsg;
        }

        public b.i getType() {
            return this.type;
        }

        public String getUrl() {
            return this.url;
        }
    }

    /* JADX INFO: renamed from: Om.f$g, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: AlimtalkViewItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.bubble.alimtalk.view.AlimtalkViewItem$setAddChClickListener$1$1", f = "AlimtalkViewItem.kt", l = {99}, m = "invokeSuspend")
    public static final class C0823g extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ View E;
        public final /* synthetic */ Button F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0823g(View view, Button button, Continuation<? super C0823g> continuation) {
            super(2, continuation);
            this.E = view;
            this.F = button;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC0820f.this.new C0823g(this.E, this.F, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                AbstractC0820f abstractC0820f = AbstractC0820f.this;
                View view = this.E;
                Button button = this.F;
                this.C = 1;
                if (abstractC0820f.U(view, button, this) == objF) {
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

    /* JADX INFO: renamed from: Om.f$h */
    /* JADX INFO: compiled from: AlimtalkViewItem.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Om/f$h", "LbU/E$b;", "", "b", "()V", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class h implements E.b {
        public final /* synthetic */ Context b;

        public h(Context context) {
            this.b = context;
        }

        public void a() {
            if (AbstractC0820f.this.addChannelMutex.h()) {
                a.a.c(AbstractC0820f.this.addChannelMutex, (Object) null, 1, (Object) null);
            }
            C3093Z.g(2132019104, 0, this.b, 0L, 10, null);
        }

        public void b() {
            if (AbstractC0820f.this.addChannelMutex.h()) {
                a.a.c(AbstractC0820f.this.addChannelMutex, (Object) null, 1, (Object) null);
            }
            C3093Z.g(2132023850, 0, this.b, 0L, 10, null);
        }
    }

    /* JADX INFO: renamed from: Om.f$i, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: AlimtalkViewItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.bubble.alimtalk.view.AlimtalkViewItem$tryStartAddChannelProcess$2", f = "AlimtalkViewItem.kt", l = {122, EnumC2825b.GCM_TAG_BITS_LENGTH}, m = "invokeSuspend")
    public static final class C0824i extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public Object C;
        public Object D;
        public Object E;
        public int F;
        public /* synthetic */ Object G;
        public final /* synthetic */ View I;
        public final /* synthetic */ Button J;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0824i(View view, Button button, Continuation<? super C0824i> continuation) {
            super(2, continuation);
            this.I = view;
            this.J = button;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0824i c0824i = AbstractC0820f.this.new C0824i(this.I, this.J, continuation);
            c0824i.G = obj;
            return c0824i;
        }

        /* JADX WARN: Removed duplicated region for block: B:38:0x00c8  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 206
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.AbstractC0820f.C0824i.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    public AbstractC0820f(Context context, AlimtalkAttachment alimtalkAttachment) {
        Intrinsics.j(context, "context");
        this.context = context;
        this.attachment = alimtalkAttachment;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.i(layoutInflaterFrom, "from(...)");
        this.inflater = layoutInflaterFrom;
        this.addChannelMutex = g.b(false, 1, (Object) null);
    }

    public static final void K(AbstractC0820f abstractC0820f, View view, Button button, View view2) {
        v vVarA;
        abstractC0820f.H(view);
        Intrinsics.g(view2);
        B bA = o0.a(view2);
        if (bA == null || (vVarA = C.a(bA)) == null) {
            return;
        }
        i.d(vVarA, (CoroutineContext) null, (O) null, abstractC0820f.new C0823g(view, button, null), 3, (Object) null);
    }

    public static final void P(AbstractC0820f abstractC0820f, Link link, View view, View view2) {
        String lew;
        if (s50.b.a(500L) && abstractC0820f.p().o() && abstractC0820f.w()) {
            if (link == null && (link = abstractC0820f.p().getLink()) == null) {
                return;
            }
            String lat = link.getLat();
            if (lat == null || StringsKt__StringsKt.z0(lat)) {
                link.j("inweb");
            }
            String lca = link.getLca();
            boolean z = true;
            boolean z2 = false;
            if (lca == null || StringsKt__StringsKt.z0(lca)) {
                lew = link.getLew();
                if (lew == null || StringsKt__StringsKt.z0(lew)) {
                    lew = link.getLmo();
                } else {
                    z2 = true;
                }
            } else {
                lew = link.getLca();
            }
            if (!abstractC0820f.F(link, lew, z2)) {
                String la = link.getLa();
                if (la == null || StringsKt__StringsKt.z0(la)) {
                    lew = link.getLew();
                    if (lew == null || StringsKt__StringsKt.z0(lew)) {
                        lew = link.getLmo();
                    }
                    abstractC0820f.y(link, lew, z);
                } else {
                    lew = link.getLa();
                }
                z = z2;
                abstractC0820f.y(link, lew, z);
            }
            if (view.getTag(2131362048) != null) {
                Object tag = view.getTag(2131362048);
                Intrinsics.h(tag, "null cannot be cast to non-null type kotlin.String");
                String str = (String) tag;
                if (lew == null) {
                    lew = "";
                }
                abstractC0820f.G(lew, str);
            }
        }
    }

    public static final void T(AbstractC0820f abstractC0820f) {
        if (abstractC0820f.addChannelMutex.h()) {
            a.a.c(abstractC0820f.addChannelMutex, (Object) null, 1, (Object) null);
        }
    }

    public static final Unit m(Throwable th) {
        C3230H.k();
        return Unit.a;
    }

    public final Object A(Friend friend, Continuation<? super PlusFriendProfileResult> continuation) {
        return i.g(d0.b(), new C0822d(friend, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B(android.content.Context r10, kotlin.coroutines.Continuation<? super com.kakao.talk.db.model.Friend> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof ry0.AbstractC0820f.e
            if (r0 == 0) goto L13
            r0 = r11
            Om.f$e r0 = (ry0.AbstractC0820f.e) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            Om.f$e r0 = new Om.f$e
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r9 = r0.C
            r10 = r9
            android.content.Context r10 = (android.content.Context) r10
            kotlin.ResultKt.b(r11)
        L2d:
            r4 = r10
            goto L45
        L2f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L37:
            kotlin.ResultKt.b(r11)
            r0.C = r10
            r0.F = r3
            java.lang.Object r11 = r9.z(r0)
            if (r11 != r1) goto L2d
            return r1
        L45:
            com.kakao.talk.db.model.Friend r11 = (com.kakao.talk.db.model.Friend) r11
            r9 = 0
            if (r11 != 0) goto L57
            r7 = 10
            r8 = 0
            r2 = 2132019104(0x7f1407a0, float:1.9676533E38)
            r3 = 0
            r5 = 0
            ry0.C3093Z.g(r2, r3, r4, r5, r7, r8)
            return r9
        L57:
            boolean r10 = r11.E0()
            if (r10 == 0) goto L6c
            com.kakao.talk.widget.dialog.ErrorAlertDialogHelper$Builder r10 = com.kakao.talk.widget.dialog.ErrorAlertDialogHelper.builderWithAppContext()
            r11 = 2132026167(0x7f142337, float:1.9690859E38)
            com.kakao.talk.widget.dialog.ErrorAlertDialogHelper$Builder r10 = r10.setMessage(r11)
            r10.show()
            return r9
        L6c:
            boolean r10 = r11.M0()
            if (r10 == 0) goto L7f
            r7 = 10
            r8 = 0
            r2 = 2132019105(0x7f1407a1, float:1.9676535E38)
            r3 = 0
            r5 = 0
            ry0.C3093Z.g(r2, r3, r4, r5, r7, r8)
            return r9
        L7f:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.AbstractC0820f.B(android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void C(PlusFriendProfileResult result, long channelId, ButtonType buttonType, Context context) {
        AuthInfo authInfoA;
        if (!l.a.r(result.e()) || result.d() == null) {
            C3093Z.g(2132019371, 0, context, 0L, 10, null);
            V();
        } else if (result.d().isAdult() && (authInfoA = result.a()) != null && !authInfoA.isVerified()) {
            y.d(context, result.a(), result.d().getName(), new DialogInterface.OnDismissListener() { // from class: Om.c
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    AbstractC0820f.D(dialogInterface);
                }
            });
            V();
        } else if (buttonType == ButtonType.ADDCH2) {
            l(channelId, context);
        } else {
            S(channelId, context);
        }
    }

    public final void E(Link link, String url) {
        C0089f c0089f = new C0089f(link, url);
        Activity activityD = d.d(this.context);
        if (activityD == null) {
            return;
        }
        com.kakao.talk.model.kakaolink.a.a.p(c0089f, activityD, s(), this.chatLog, (String) null, p().getServiceId());
    }

    public final boolean F(Link link, String url, boolean isExternalUrl) {
        if (url != null && !StringsKt__StringsKt.z0(url)) {
            k.a aVar = k.a;
            if (aVar.b(Uri.parse(url))) {
                if (aVar.a(Uri.parse(url), s().y1())) {
                    return true;
                }
            } else {
                if (f.R.a(url)) {
                    Tp.a.a.b(new C1938i(28, url));
                    return true;
                }
                if (isExternalUrl) {
                    Uri uri = Uri.parse(url);
                    Intrinsics.i(uri, "parse(...)");
                    this.context.startActivity(Dr.c.m(uri));
                    return true;
                }
                HashMap map = new HashMap();
                map.put("BillingReferer", "talk_chatroom_msg");
                map.put("chatRoomId", String.valueOf(s().getId()));
                c cVar = this.chatLog;
                if (cVar != null) {
                    String attachment = cVar.getAttachment();
                    if (attachment == null) {
                        attachment = "";
                    }
                    map.put("attachment", attachment);
                }
                Uri uri2 = Uri.parse(url);
                Intrinsics.i(uri2, "parse(...)");
                if (Dr.c.a(uri2, this.context, map, true, a.c.a)) {
                    return true;
                }
            }
            Intent uri3 = null;
            if (s.Y(url, "intent://", false, 2, (Object) null)) {
                try {
                    uri3 = Intent.parseUri(url, 1);
                } catch (Exception unused) {
                }
            } else if ((s.Y(url, "http", false, 2, (Object) null) || s.Y(url, "https", false, 2, (Object) null)) && Intrinsics.e(link.getLat(), "inweb")) {
                uri3 = IntentUtils.F(this.context, url, O3.C(s()), "cl");
                Intrinsics.g(uri3.putExtra("auth", link.h()));
            } else {
                uri3 = new Intent("android.intent.action.VIEW", Uri.parse(url));
            }
            if (uri3 != null) {
                uri3.setFlags(Op.c.SECRET_CHAT_TYPE);
                try {
                    this.context.startActivity(uri3);
                    return true;
                } catch (ActivityNotFoundException unused2) {
                }
            }
        }
        return false;
    }

    public final void G(String clickUrl, String clickPos) {
        Intrinsics.j(clickUrl, "clickUrl");
        Intrinsics.j(clickPos, "clickPos");
        C1579a c1579a = C1579a.a;
        C2730t c2730tS = s();
        c cVar = this.chatLog;
        c1579a.c(c2730tS, cVar != null ? cVar.getId() : 0L, p(), clickUrl, clickPos);
    }

    public final void H(View view) {
        if (view.getTag(2131362048) != null) {
            Object tag = view.getTag(2131362048);
            Intrinsics.h(tag, "null cannot be cast to non-null type kotlin.String");
            G("", (String) tag);
        }
    }

    public final void I(Runnable success) {
        Intrinsics.j(success, "success");
        C1579a c1579a = C1579a.a;
        C2730t c2730tS = s();
        c cVar = this.chatLog;
        c1579a.d(c2730tS, cVar != null ? cVar.getId() : 0L, p(), success);
    }

    public final void J(final View view, final Button button) {
        Intrinsics.j(button, "button");
        if (view == null) {
            return;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: Om.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AbstractC0820f.K(this.C, view, button, view2);
            }
        });
    }

    public final void L(AlimtalkAttachment alimtalkAttachment) {
        this.attachment = alimtalkAttachment;
    }

    public final void M(C2730t chatRoom, c chatLog) {
        Intrinsics.j(chatRoom, "chatRoom");
        N(chatRoom);
        this.chatLog = chatLog;
    }

    public final void N(C2730t c2730t) {
        Intrinsics.j(c2730t, "<set-?>");
        this.chatRoom = c2730t;
    }

    public final void O(final View view, final Link link) {
        if (view != null) {
            view.setOnClickListener(new KLinkify.d(new View.OnClickListener() { // from class: Om.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AbstractC0820f.P(this.C, link, view, view2);
                }
            }));
        }
        if (view != null) {
            view.setOnLongClickListener(this.longClickListener);
        }
    }

    public final void Q(View.OnLongClickListener onLongClickListener) {
        this.longClickListener = onLongClickListener;
    }

    public final boolean R(Uri uri) {
        Intrinsics.j(uri, "uri");
        String string = uri.toString();
        Intrinsics.i(string, "toString(...)");
        if (!com.kakao.talk.util.i.s.matcher(string).matches()) {
            string = "http://" + string;
        }
        String host = Uri.parse(string).getHost();
        Intrinsics.g(host);
        Locale locale = Locale.getDefault();
        Intrinsics.i(locale, "getDefault(...)");
        String lowerCase = host.toLowerCase(locale);
        Intrinsics.i(lowerCase, "toLowerCase(...)");
        return lM.a.a.r(string) || Intrinsics.e(lowerCase, Kp.a.PLAY_STORE_HOST) || Intrinsics.e(lowerCase, Kp.a.KAKAO_AGIT_HOST_1) || s.I(lowerCase, Kp.a.KAKAO_AGIT_HOST_2, false, 2, (Object) null) || s.I(lowerCase, Kp.a.KAKAO_AGIT_HOST_3, false, 2, (Object) null);
    }

    public final void S(long profileId, Context context) {
        E e2 = E.a;
        h hVar = new h(context);
        Runnable runnable = new Runnable() { // from class: Om.e
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC0820f.T(this.C);
            }
        };
        String serviceId = p().getServiceId();
        if (serviceId == null) {
            serviceId = "";
        }
        E.s(e2, hVar, profileId, runnable, serviceId, Ip.d.CHAT_BUBBLE_MINI, false, (FragmentActivity) null, (Long) null, (Function1) null, 480, (Object) null);
    }

    public final Object U(View view, Button button, Continuation<? super Unit> continuation) {
        Object objG = i.g(d0.c(), new C0824i(view, button, null), continuation);
        return objG == rx0.a.f() ? objG : Unit.a;
    }

    public final void V() {
        if (this.addChannelMutex.h()) {
            a.a.c(this.addChannelMutex, (Object) null, 1, (Object) null);
        }
    }

    public abstract void W(ViewGroup layout);

    public final void l(long profileId, Context context) {
        c cVar = this.chatLog;
        i.d(V1.a(), (CoroutineContext) null, (O) null, new M(context, profileId, w.n(new Pair[]{TuplesKt.a("sid", p().getServiceId()), TuplesKt.a("did", p().getDocId()), TuplesKt.a("sdid", p().getSubDocId()), TuplesKt.a("tdid", p().getTagDocId()), TuplesKt.a("clientMsgId", String.valueOf(cVar != null ? cVar.getId() : 0L))}), this, null), 3, (Object) null).p(new Function1() { // from class: Om.d
            public final Object invoke(Object obj) {
                return AbstractC0820f.m((Throwable) obj);
            }
        });
    }

    public abstract void n(ViewGroup layout);

    public void o(TextView view) {
        if (view != null) {
            view.setTag(2131366372, null);
        }
    }

    public final AlimtalkInfo p() {
        AlimtalkAttachment alimtalkAttachment = this.attachment;
        AlimtalkInfo info = null;
        if ((alimtalkAttachment != null ? alimtalkAttachment.getInfo() : null) == null) {
            info = new AlimtalkInfo((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Boolean) null, false, (Link) null, (AlimtalkHeader) null, 32767, (DefaultConstructorMarker) null);
        } else {
            AlimtalkAttachment alimtalkAttachment2 = this.attachment;
            if (alimtalkAttachment2 != null) {
                info = alimtalkAttachment2.getInfo();
            }
        }
        Intrinsics.h(info, "null cannot be cast to non-null type com.kakao.talk.bubble.alimtalk.model.AlimtalkInfo");
        return info;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final AlimtalkAttachment getAttachment() {
        return this.attachment;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final c getChatLog() {
        return this.chatLog;
    }

    public final C2730t s() {
        C2730t c2730t = this.chatRoom;
        if (c2730t != null) {
            return c2730t;
        }
        Intrinsics.B("chatRoom");
        return null;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final LayoutInflater getInflater() {
        return this.inflater;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final View.OnLongClickListener getLongClickListener() {
        return this.longClickListener;
    }

    public boolean w() {
        return true;
    }

    public boolean x() {
        return true;
    }

    public final void y(Link link, String url, boolean isExternalUrl) {
        if (url == null || StringsKt__StringsKt.z0(url)) {
            return;
        }
        if (f.R.a(url)) {
            Tp.a.a.b(new C1938i(28, url));
            return;
        }
        Uri uri = Uri.parse(url);
        Intrinsics.i(uri, "parse(...)");
        if (!R(uri) && !isExternalUrl) {
            E(link, url);
            return;
        }
        Uri uri2 = Uri.parse(url);
        Intrinsics.i(uri2, "parse(...)");
        this.context.startActivity(Dr.c.m(uri2));
    }

    public final Object z(Continuation<? super Friend> continuation) {
        return i.g(d0.b(), new C0821c(null), continuation);
    }

    public static final void D(DialogInterface dialogInterface) {
    }
}
