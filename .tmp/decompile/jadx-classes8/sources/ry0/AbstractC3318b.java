package ry0;

import L00.v0;
import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.net.UrlQuerySanitizer;
import android.os.Bundle;
import com.kakao.talk.activity.authenticator.auth.subdevice.passcode.input.LoginPassCodeActivity;
import com.kakao.talk.bubble.universal.data.model.UniversalLinkData;
import com.kakao.talk.core.ui.widget.dialog.b;
import com.kakao.talk.db.model.chatlog.c;
import com.kakao.talk.manager.ShareManager;
import com.kakao.talk.net.retrofit.service.GenericService;
import eA.C1938i;
import java.util.List;
import java.util.Map;
import jp.C2844b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import mf.O3;
import org.json.JSONObject;
import rx0.a;
import ry0.AbstractC3329i;
import ry0.C0710j;
import ry0.C0800d;
import ry0.C2730t;
import ry0.C3093Z;
import ry0.C3226D;
import ry0.EnumC1925a;
import ry0.N;
import ry0.O;
import ry0.d0;
import ry0.p;
import yP.d;

/* JADX INFO: renamed from: yn.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BaseUniversalLinkProcessor.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0002\b\t\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\nH$¢\u0006\u0004\b\u0010\u0010\u0011JM\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\u000fH$¢\u0006\u0004\b\u0013\u0010\u0014J>\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0004\b\u0015\u0010\u0016JF\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0017\u0010\u0018J<\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ4\u0010\u001e\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010 \u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b \u0010!J'\u0010\"\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010#J1\u0010$\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b(\u0010'J\u0017\u0010)\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b)\u0010'J!\u0010*\u001a\u00020\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b*\u0010+J1\u0010,\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b,\u0010%J'\u0010-\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b-\u0010.J \u0010/\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b/\u00100J+\u00102\u001a\u0002012\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b2\u00103J+\u00104\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b4\u00105J\u001f\u00106\u001a\u0002012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u0002012\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b8\u00109¨\u0006:"}, d2 = {"Lyn/b;", "Lyn/j;", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "Lhp/t;", "chatRoom", "", "url", "Landroid/net/Uri;", "uri", "sid", "", "g", "(Landroid/content/Context;Lcom/kakao/talk/db/model/chatlog/c;Lhp/t;Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;)Z", "auth", "h", "(Landroid/content/Context;Lcom/kakao/talk/db/model/chatlog/c;Lhp/t;Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Z)Z", "b", "(Landroid/content/Context;Lcom/kakao/talk/db/model/chatlog/c;Lhp/t;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "(Landroid/content/Context;Lcom/kakao/talk/db/model/chatlog/c;Lhp/t;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;", "linkData", "Lyn/i;", "c", "(Landroid/content/Context;Lcom/kakao/talk/db/model/chatlog/c;Lhp/t;Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "v", "(Landroid/content/Context;Lcom/kakao/talk/db/model/chatlog/c;Lhp/t;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "z", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "w", "(Landroid/net/Uri;Lhp/t;Lcom/kakao/talk/db/model/chatlog/c;)Z", "r", "(Landroid/content/Context;Lcom/kakao/talk/db/model/chatlog/c;Lhp/t;Landroid/net/Uri;)Z", "q", "(Landroid/net/Uri;)Z", "s", "t", "p", "(Lcom/kakao/talk/db/model/chatlog/c;Landroid/net/Uri;)Z", "y", "x", "(Lhp/t;Lcom/kakao/talk/db/model/chatlog/c;Landroid/net/Uri;)Z", "A", "(Landroid/content/Context;Lhp/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "n", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "l", "(Landroid/content/Context;Lcom/kakao/talk/db/model/chatlog/c;Ljava/lang/String;)Z", "j", "(Landroid/content/Context;Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;)V", "u", "(Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public abstract class AbstractC3318b implements InterfaceC3330j {

    /* JADX INFO: renamed from: yn.b$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: BaseUniversalLinkProcessor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.bubble.universal.utils.BaseUniversalLinkProcessor$executePageActionScheme$1", f = "BaseUniversalLinkProcessor.kt", l = {}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ Context D;
        public final /* synthetic */ c E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(Context context, c cVar, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = context;
            this.E = cVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(this.D, this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            ShareManager.O0(this.D, this.E, false, 4, (Object) null);
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: yn.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BaseUniversalLinkProcessor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.bubble.universal.utils.BaseUniversalLinkProcessor", f = "BaseUniversalLinkProcessor.kt", l = {127, 136, 145, 155}, m = "executeSchemeWithAction$suspendImpl")
    public static final class C0513b extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public Object F;
        public /* synthetic */ Object G;
        public int I;

        public C0513b(Continuation<? super C0513b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.G = obj;
            this.I |= Integer.MIN_VALUE;
            return AbstractC3318b.m(AbstractC3318b.this, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: yn.b$c, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: BaseUniversalLinkProcessor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.bubble.universal.utils.BaseUniversalLinkProcessor$onClickDialogAction$1", f = "BaseUniversalLinkProcessor.kt", l = {454}, m = "invokeSuspend")
    public static final class C3319c extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public final /* synthetic */ UniversalLinkData E;
        public final /* synthetic */ GenericService F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3319c(UniversalLinkData universalLinkData, GenericService genericService, Continuation<? super C3319c> continuation) {
            super(2, continuation);
            this.E = universalLinkData;
            this.F = genericService;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C3319c c3319c = new C3319c(this.E, this.F, continuation);
            c3319c.D = obj;
            return c3319c;
        }

        public final Object invokeSuspend(Object obj) {
            Object objB;
            Object obj2;
            Object obj3;
            String str;
            Object objF = a.f();
            int i = this.C;
            try {
                if (i == 0) {
                    ResultKt.b(obj);
                    UniversalLinkData universalLinkData = this.E;
                    GenericService genericService = this.F;
                    Result.Companion companion = Result.D;
                    Boolean auth = universalLinkData.getAuth();
                    if (auth == null || !auth.booleanValue()) {
                        obj2 = null;
                        obj3 = null;
                    } else {
                        Map mapF = d.a.f();
                        obj3 = mapF.get("Authorization");
                        obj2 = mapF.get("S");
                    }
                    String strM = universalLinkData.m();
                    Intrinsics.g(strM);
                    this.C = 1;
                    obj = genericService.b((String) obj3, (String) obj2, strM, this);
                    if (obj == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                str = (String) obj;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.D;
                objB = Result.b(ResultKt.a(th));
            }
            if (str == null) {
                return Unit.a;
            }
            C3093Z.h(new JSONObject(str).getString("msg"), 0, null, 6, null);
            objB = Result.b(Unit.a);
            Result.e(objB);
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: yn.b$d, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: BaseUniversalLinkProcessor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "Lyn/i$a;", "<anonymous>", "(Lry0/M;)Lyn/i$a;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.bubble.universal.utils.BaseUniversalLinkProcessor$preCheckForLinkAction$2", f = "BaseUniversalLinkProcessor.kt", l = {177}, m = "invokeSuspend")
    public static final class C3320d extends SuspendLambda implements Function2<ry0.M, Continuation<? super AbstractC3329i.Done>, Object> {
        public int C;
        public final /* synthetic */ Context E;
        public final /* synthetic */ C2730t F;
        public final /* synthetic */ String G;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3320d(Context context, C2730t c2730t, String str, Continuation<? super C3320d> continuation) {
            super(2, continuation);
            this.E = context;
            this.F = c2730t;
            this.G = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC3318b.this.new C3320d(this.E, this.F, this.G, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                AbstractC3318b abstractC3318b = AbstractC3318b.this;
                Context context = this.E;
                C2730t c2730t = this.F;
                this.C = 1;
                obj = abstractC3318b.A(context, c2730t, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                return null;
            }
            return new AbstractC3329i.Done(this.G);
        }

        public final Object invoke(ry0.M m, Continuation<? super AbstractC3329i.Done> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: yn.b$e, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: BaseUniversalLinkProcessor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "Lyn/i$a;", "<anonymous>", "(Lry0/M;)Lyn/i$a;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.bubble.universal.utils.BaseUniversalLinkProcessor$preCheckForLinkAction$3", f = "BaseUniversalLinkProcessor.kt", l = {187}, m = "invokeSuspend")
    public static final class C3321e extends SuspendLambda implements Function2<ry0.M, Continuation<? super AbstractC3329i.Done>, Object> {
        public int C;
        public final /* synthetic */ Context E;
        public final /* synthetic */ String F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3321e(Context context, String str, Continuation<? super C3321e> continuation) {
            super(2, continuation);
            this.E = context;
            this.F = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC3318b.this.new C3321e(this.E, this.F, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                AbstractC3318b abstractC3318b = AbstractC3318b.this;
                Context context = this.E;
                this.C = 1;
                obj = abstractC3318b.z(context, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                return null;
            }
            return new AbstractC3329i.Done(this.F);
        }

        public final Object invoke(ry0.M m, Continuation<? super AbstractC3329i.Done> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: yn.b$f */
    /* JADX INFO: compiled from: BaseUniversalLinkProcessor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class f implements Function1<Throwable, Unit> {
        public final /* synthetic */ b C;

        public f(b bVar) {
            this.C = bVar;
        }

        public final void a(Throwable th) {
            this.C.dismiss();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: yn.b$g */
    /* JADX INFO: compiled from: BaseUniversalLinkProcessor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class g implements Function2<Dialog, Object, Unit> {
        public final /* synthetic */ ry0.n<Boolean> C;

        /* JADX WARN: Multi-variable type inference failed */
        public g(ry0.n<? super Boolean> nVar) {
            this.C = nVar;
        }

        public final void a(Dialog dialog, Object obj) {
            Intrinsics.j(dialog, "<unused var>");
            if (this.C.isActive()) {
                ry0.n<Boolean> nVar = this.C;
                Result.Companion companion = Result.D;
                nVar.resumeWith(Result.b(Boolean.TRUE));
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Dialog) obj, obj2);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: yn.b$h */
    /* JADX INFO: compiled from: BaseUniversalLinkProcessor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class h implements Function2<Dialog, Object, Unit> {
        public final /* synthetic */ ry0.n<Boolean> C;

        /* JADX WARN: Multi-variable type inference failed */
        public h(ry0.n<? super Boolean> nVar) {
            this.C = nVar;
        }

        public final void a(Dialog dialog, Object obj) {
            Intrinsics.j(dialog, "<unused var>");
            if (this.C.isActive()) {
                ry0.n<Boolean> nVar = this.C;
                Result.Companion companion = Result.D;
                nVar.resumeWith(Result.b(Boolean.FALSE));
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Dialog) obj, obj2);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: yn.b$i */
    /* JADX INFO: compiled from: BaseUniversalLinkProcessor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class i implements DialogInterface.OnDismissListener {
        public final /* synthetic */ ry0.n<Boolean> C;

        /* JADX WARN: Multi-variable type inference failed */
        public i(ry0.n<? super Boolean> nVar) {
            this.C = nVar;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            if (this.C.isActive()) {
                ry0.n<Boolean> nVar = this.C;
                Result.Companion companion = Result.D;
                nVar.resumeWith(Result.b(Boolean.FALSE));
            }
        }
    }

    /* JADX INFO: renamed from: yn.b$j */
    /* JADX INFO: compiled from: BaseUniversalLinkProcessor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class j implements Function1<Throwable, Unit> {
        public final /* synthetic */ b C;

        public j(b bVar) {
            this.C = bVar;
        }

        public final void a(Throwable th) {
            this.C.dismiss();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: yn.b$l */
    /* JADX INFO: compiled from: BaseUniversalLinkProcessor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class l implements Function2<Dialog, Object, Unit> {
        public final /* synthetic */ C2730t C;
        public final /* synthetic */ ry0.n<Boolean> D;

        /* JADX WARN: Multi-variable type inference failed */
        public l(C2730t c2730t, ry0.n<? super Boolean> nVar) {
            this.C = c2730t;
            this.D = nVar;
        }

        public final void a(Dialog dialog, Object obj) {
            Intrinsics.j(dialog, "<unused var>");
            if (C3226D.a(obj instanceof Bundle ? (Bundle) obj : null)) {
                this.C.J1();
            }
            if (this.D.isActive()) {
                ry0.n<Boolean> nVar = this.D;
                Result.Companion companion = Result.D;
                nVar.resumeWith(Result.b(Boolean.TRUE));
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Dialog) obj, obj2);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: yn.b$m, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: BaseUniversalLinkProcessor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C3322m implements Function2<Dialog, Object, Unit> {
        public final /* synthetic */ ry0.n<Boolean> C;

        /* JADX WARN: Multi-variable type inference failed */
        public C3322m(ry0.n<? super Boolean> nVar) {
            this.C = nVar;
        }

        public final void a(Dialog dialog, Object obj) {
            Intrinsics.j(dialog, "<unused var>");
            if (this.C.isActive()) {
                ry0.n<Boolean> nVar = this.C;
                Result.Companion companion = Result.D;
                nVar.resumeWith(Result.b(Boolean.FALSE));
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Dialog) obj, obj2);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: yn.b$n */
    /* JADX INFO: compiled from: BaseUniversalLinkProcessor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class n implements DialogInterface.OnDismissListener {
        public final /* synthetic */ ry0.n<Boolean> C;

        /* JADX WARN: Multi-variable type inference failed */
        public n(ry0.n<? super Boolean> nVar) {
            this.C = nVar;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            if (this.C.isActive()) {
                ry0.n<Boolean> nVar = this.C;
                Result.Companion companion = Result.D;
                nVar.resumeWith(Result.b(Boolean.FALSE));
            }
        }
    }

    public static /* synthetic */ Object i(AbstractC3318b abstractC3318b, Context context, c cVar, C2730t c2730t, String str, String str2, Continuation<? super Boolean> continuation) {
        Uri uri;
        boolean zG = false;
        if (str == null || (uri = Uri.parse(str)) == null) {
            return Boxing.a(false);
        }
        if (!abstractC3318b.r(context, cVar, c2730t, uri)) {
            return Boxing.a(false);
        }
        try {
            zG = abstractC3318b.g(context, cVar, c2730t, str, uri, str2);
        } catch (Exception unused) {
        }
        return Boxing.a(zG);
    }

    public static final Unit k(AbstractC3318b abstractC3318b, UniversalLinkData universalLinkData, Dialog dialog, Object obj) {
        Intrinsics.j(dialog, "<unused var>");
        abstractC3318b.u(universalLinkData);
        return Unit.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x0164, code lost:
    
        if (r14 != r0) goto L83;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d1 A[Catch: Exception -> 0x016c, TryCatch #0 {Exception -> 0x016c, blocks: (B:15:0x0030, B:83:0x0167, B:20:0x0050, B:49:0x00cc, B:52:0x00d1, B:54:0x00db, B:23:0x0063, B:75:0x0144, B:78:0x0149, B:26:0x007b, B:63:0x010b, B:66:0x0110, B:32:0x0088, B:34:0x008e, B:42:0x00a6, B:45:0x00af, B:56:0x00e5, B:80:0x0156, B:59:0x00f2, B:68:0x0121, B:71:0x012d), top: B:89:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x010f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0110 A[Catch: Exception -> 0x016c, TryCatch #0 {Exception -> 0x016c, blocks: (B:15:0x0030, B:83:0x0167, B:20:0x0050, B:49:0x00cc, B:52:0x00d1, B:54:0x00db, B:23:0x0063, B:75:0x0144, B:78:0x0149, B:26:0x007b, B:63:0x010b, B:66:0x0110, B:32:0x0088, B:34:0x008e, B:42:0x00a6, B:45:0x00af, B:56:0x00e5, B:80:0x0156, B:59:0x00f2, B:68:0x0121, B:71:0x012d), top: B:89:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0148 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0149 A[Catch: Exception -> 0x016c, TryCatch #0 {Exception -> 0x016c, blocks: (B:15:0x0030, B:83:0x0167, B:20:0x0050, B:49:0x00cc, B:52:0x00d1, B:54:0x00db, B:23:0x0063, B:75:0x0144, B:78:0x0149, B:26:0x007b, B:63:0x010b, B:66:0x0110, B:32:0x0088, B:34:0x008e, B:42:0x00a6, B:45:0x00af, B:56:0x00e5, B:80:0x0156, B:59:0x00f2, B:68:0x0121, B:71:0x012d), top: B:89:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object m(ry0.AbstractC3318b r8, android.content.Context r9, com.kakao.talk.db.model.chatlog.c r10, ry0.C2730t r11, com.kakao.talk.bubble.universal.data.model.UniversalLinkData r12, java.lang.String r13, kotlin.coroutines.Continuation<? super ry0.AbstractC3329i> r14) {
        /*
            Method dump skipped, instruction units count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.AbstractC3318b.m(yn.b, android.content.Context, com.kakao.talk.db.model.chatlog.c, hp.t, com.kakao.talk.bubble.universal.data.model.UniversalLinkData, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object o(AbstractC3318b abstractC3318b, Context context, c cVar, C2730t c2730t, String str, String str2, boolean z, Continuation<? super Boolean> continuation) {
        Uri uri;
        boolean zH = false;
        if (str == null || (uri = Uri.parse(str)) == null) {
            return Boxing.a(false);
        }
        if (!abstractC3318b.r(context, cVar, c2730t, uri)) {
            return Boxing.a(false);
        }
        try {
            zH = abstractC3318b.h(context, cVar, c2730t, str, uri, str2, z);
        } catch (Exception unused) {
        }
        return Boxing.a(zH);
    }

    public final Object A(Context context, C2730t c2730t, Continuation<? super Boolean> continuation) {
        p pVar = new p(IntrinsicsKt__IntrinsicsJvmKt.c(continuation), 1);
        pVar.A();
        b bVarE = b.a.r(b.Companion.d(b.INSTANCE, context, null, 2, null).E(2132018681), 2132018631, false, 2, null).N(k.C).o(true).S(2132025738, new l(c2730t, pVar)).G(2132017156, new C3322m(pVar)).O(new n(pVar)).e();
        bVarE.X3();
        pVar.P(new j(bVarE));
        Object objT = pVar.t();
        if (objT == a.f()) {
            DebugProbesKt.c(continuation);
        }
        return objT;
    }

    @Override // ry0.InterfaceC3330j
    public Object a(Context context, c cVar, C2730t c2730t, String str, String str2, boolean z, Continuation<? super Boolean> continuation) {
        return o(this, context, cVar, c2730t, str, str2, z, continuation);
    }

    @Override // ry0.InterfaceC3330j
    public Object b(Context context, c cVar, C2730t c2730t, String str, String str2, Continuation<? super Boolean> continuation) {
        return i(this, context, cVar, c2730t, str, str2, continuation);
    }

    @Override // ry0.InterfaceC3330j
    public Object c(Context context, c cVar, C2730t c2730t, UniversalLinkData universalLinkData, String str, Continuation<? super AbstractC3329i> continuation) {
        return m(this, context, cVar, c2730t, universalLinkData, str, continuation);
    }

    public abstract boolean g(Context context, c chatLog, C2730t chatRoom, String url, Uri uri, String sid);

    public abstract boolean h(Context context, c chatLog, C2730t chatRoom, String url, Uri uri, String sid, boolean auth);

    public final void j(Context context, final UniversalLinkData linkData) {
        b.a.I(b.Companion.d(b.INSTANCE, context, null, 2, null).F(linkData.getDialogMsg()).S(2132017165, new Function2() { // from class: yn.a
            public final Object invoke(Object obj, Object obj2) {
                return AbstractC3318b.k(this.C, linkData, (Dialog) obj, obj2);
            }
        }), 2132017156, null, 2, null).k0();
    }

    public final boolean l(Context context, c chatLog, String url) {
        Uri uri;
        Context context2;
        String str;
        if (url != null && (uri = Uri.parse(url)) != null) {
            if (Intrinsics.e(uri.getHost(), "sub") && Intrinsics.e(new UrlQuerySanitizer(url).getValue("type"), "pc")) {
                try {
                    context2 = context;
                    str = url;
                    try {
                        context2.startActivity(LoginPassCodeActivity.a.b(LoginPassCodeActivity.S, context2, (String) null, str, 2, (Object) null));
                        return true;
                    } catch (ActivityNotFoundException unused) {
                    }
                } catch (ActivityNotFoundException unused2) {
                    context2 = context;
                    str = url;
                }
            } else {
                context2 = context;
                str = url;
                if (chatLog == null) {
                    return false;
                }
                if (Intrinsics.e(str, "kakaotalk://action/share")) {
                    Tp.a.a.b(new C1938i(50, new Object[]{Boolean.FALSE, chatLog}));
                    return true;
                }
                if (Intrinsics.e(str, "kakaotalk://action/share/me")) {
                    ry0.i.d(N.a(d0.b()), (CoroutineContext) null, (O) null, new M(context2, chatLog, null), 3, (Object) null);
                    return true;
                }
            }
        }
        return false;
    }

    public final void n(Context context, String url, String sid) {
        Uri uri;
        try {
            EnumC1925a.C021.action(1).e("p", sid).e("d", "web").e("e", url);
            if (url != null && (uri = Uri.parse(url)) != null) {
                context.startActivity(Dr.c.m(uri));
            }
        } catch (Exception unused) {
        }
    }

    public final boolean p(c chatLog, Uri uri) {
        if (chatLog == null || chatLog.getReferer() != Op.a.BOT.getValue()) {
            return (Intrinsics.e(uri.getScheme(), "kakaotalk") && Intrinsics.e(uri.getHost(), "leverage")) || Intrinsics.e(uri.getScheme(), "kakaobot");
        }
        return false;
    }

    public final boolean q(Uri uri) {
        return s(uri) || t(uri);
    }

    public final boolean r(Context context, c chatLog, C2730t chatRoom, Uri uri) {
        if (O3.C(chatRoom) || !q(uri)) {
            return (O3.C(chatRoom) || !p(chatLog, uri)) && !y(context, chatLog, chatRoom, uri);
        }
        return false;
    }

    public final boolean s(Uri uri) {
        if (Intrinsics.e(uri.getScheme(), "kakaoplus") && Intrinsics.e(uri.getHost(), "plusfriend")) {
            List<String> pathSegments = uri.getPathSegments();
            Intrinsics.i(pathSegments, "getPathSegments(...)");
            String str = (String) CollectionsKt.getOrNull(pathSegments, 0);
            List<String> pathSegments2 = uri.getPathSegments();
            Intrinsics.i(pathSegments2, "getPathSegments(...)");
            String str2 = (String) CollectionsKt.getOrNull(pathSegments2, 1);
            if (Intrinsics.e(str, "talk")) {
                return CollectionsKt.contains(CollectionsKt.listOf(new String[]{"chat", "bot"}), str2);
            }
            if (Intrinsics.e(str, "chat")) {
                return true;
            }
        }
        if (Intrinsics.e(uri.getHost(), C0710j.P)) {
            List<String> pathSegments3 = uri.getPathSegments();
            Intrinsics.i(pathSegments3, "getPathSegments(...)");
            if (Intrinsics.e(CollectionsKt.getOrNull(pathSegments3, 0), "talk")) {
                List<String> pathSegments4 = uri.getPathSegments();
                Intrinsics.i(pathSegments4, "getPathSegments(...)");
                if (Intrinsics.e(CollectionsKt.getOrNull(pathSegments4, 1), "bot")) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean t(Uri uri) {
        String queryParameter;
        if (!Intrinsics.e("kakaotalk", uri.getScheme()) || !Intrinsics.e("inappbrowser", uri.getHost()) || (queryParameter = uri.getQueryParameter("url")) == null) {
            return false;
        }
        Uri uri2 = Uri.parse(queryParameter);
        Intrinsics.i(uri2, "parse(...)");
        return s(uri2);
    }

    public final void u(UniversalLinkData linkData) {
        if (linkData.m() == null) {
            return;
        }
        ry0.i.d(N.a(d0.a()), (CoroutineContext) null, (O) null, new C3319c(linkData, (GenericService) EP.a.a(GenericService.class), null), 3, (Object) null);
    }

    public final Object v(Context context, c cVar, C2730t c2730t, String str, Continuation<? super AbstractC3329i> continuation) {
        Uri uri;
        if (str == null || (uri = Uri.parse(str)) == null) {
            return AbstractC3329i.b.a;
        }
        if (x(c2730t, cVar, uri)) {
            return ry0.i.g(d0.c(), new C3320d(context, c2730t, str, null), continuation);
        }
        if (!r(context, cVar, c2730t, uri)) {
            return AbstractC3329i.b.a;
        }
        if (w(uri, c2730t, cVar)) {
            return ry0.i.g(d0.c(), new C3321e(context, str, null), continuation);
        }
        return null;
    }

    public final boolean w(Uri uri, C2730t chatRoom, c chatLog) {
        String scheme;
        String host;
        if (C2844b.p(chatRoom.y1()) || !com.kakao.talk.util.h.a.b(chatLog) || !Dr.c.c(uri) || (scheme = uri.getScheme()) == null || StringsKt__StringsKt.z0(scheme) || (host = uri.getHost()) == null || StringsKt__StringsKt.z0(host)) {
            return false;
        }
        return !v0.b(uri.getHost());
    }

    public final boolean x(C2730t chatRoom, c chatLog, Uri uri) {
        return C2844b.p(chatRoom.y1()) && chatLog.f() && !v0.b(uri.getHost()) && chatRoom.u6();
    }

    public final boolean y(Context context, c chatLog, C2730t chatRoom, Uri uri) {
        Op.a chatRefererType;
        if (chatLog == null || (chatRefererType = chatLog.getChatRefererType()) == null || chatRefererType != Op.a.AI_CHAT_BOT || Dr.c.c(uri)) {
            return false;
        }
        C0800d c0800d = C0800d.a;
        if (!c0800d.e(chatRoom)) {
            return true;
        }
        if (!c0800d.d(chatRoom, chatLog.getUserId())) {
            C3093Z.h(context.getString(2132017769), 0, null, 6, null);
            return true;
        }
        return false;
    }

    public final Object z(Context context, Continuation<? super Boolean> continuation) {
        p pVar = new p(IntrinsicsKt__IntrinsicsJvmKt.c(continuation), 1);
        pVar.A();
        b bVarE = b.Companion.d(b.INSTANCE, context, null, 2, null).E(2132018680).S(2132025738, new g(pVar)).G(2132017156, new h(pVar)).O(new i(pVar)).e();
        bVarE.X3();
        pVar.P(new f(bVarE));
        Object objT = pVar.t();
        if (objT == a.f()) {
            DebugProbesKt.c(continuation);
        }
        return objT;
    }

    /* JADX INFO: renamed from: yn.b$k */
    /* JADX INFO: compiled from: BaseUniversalLinkProcessor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class k implements Function1<Boolean, Unit> {
        public static final k C = new k();

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Boolean) obj).booleanValue());
            return Unit.a;
        }

        public final void a(boolean z) {
        }
    }
}
