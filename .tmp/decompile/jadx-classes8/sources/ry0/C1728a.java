package ry0;

import Gs.d;
import IZ.B;
import L00.a1;
import Mj.g;
import XK.a;
import XK.b;
import XK.f;
import XK.n;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.application.App;
import com.kakao.talk.chat.media.ChatMediaUri;
import com.kakao.talk.db.model.chatlog.m;
import com.kakao.talk.drawer.DrawerFeature;
import com.kakao.talk.manager.send.sending.ChatSendingLog;
import com.kakao.talk.widget.MediaDownloadStatus;
import com.kakao.talk.widget.MultiPhotoLayout;
import em.t;
import hC.h;
import java.io.File;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mf.O3;
import ry0.C2603J0;
import ry0.C2730t;
import ry0.N;
import ry0.O;
import ry0.d0;
import ry0.i;
import zf.i0;

/* JADX INFO: renamed from: bn.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MultiPhotoAdapter.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 V2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001WB/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ/\u0010#\u001a\u00020\b2\u0006\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u000fH\u0002¢\u0006\u0004\b#\u0010$J'\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020%2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\u00020\b2\u0006\u0010&\u001a\u00020%2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b)\u0010*J'\u0010,\u001a\u00020\b2\u0006\u0010&\u001a\u00020%2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u0003H\u0002¢\u0006\u0004\b,\u0010-J\u001f\u0010.\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b.\u0010\u001fJ%\u00102\u001a\u00020\b2\u0006\u0010/\u001a\u00020\f2\u0006\u00100\u001a\u00020 2\u0006\u00101\u001a\u00020\u0003¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020\b2\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\b2\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b8\u00107J\u001f\u0010<\u001a\u00020\u00022\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u00020\fH\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\fH\u0016¢\u0006\u0004\b>\u0010\u0013J\u001f\u0010?\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b?\u0010\u001fJ\u0017\u0010@\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b@\u0010AR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\bF\u0010C\u001a\u0004\b\u0005\u0010ER\"\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010GR\u0016\u0010H\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010?R$\u00100\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0016\u00101\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010CR\u0018\u0010P\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010OR\u0018\u0010R\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010QR\u0014\u0010U\u001a\u00020S8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010T¨\u0006X"}, d2 = {"Lbn/a;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lbn/c;", "", "isGridMode", "isChatThreadDetail", "Lkotlin/Function1;", "Landroid/view/View;", "", "updateClickable", "<init>", "(ZZLkotlin/jvm/functions/Function1;)V", "", "position", "isFirstImageLandscape", "Landroid/graphics/Point;", "F", "(IZ)Landroid/graphics/Point;", "B", "()I", "width", "height", "A", "(II)Landroid/graphics/Point;", "size", "max", "min", "E", "(III)I", "holder", "M", "(Lbn/c;I)V", "Lzf/i0;", "logItem", "targetSize", "H", "(Lzf/i0;Lbn/c;ILandroid/graphics/Point;)V", "Lcom/kakao/talk/db/model/chatlog/m;", "chatLog", "R", "(Lcom/kakao/talk/db/model/chatlog/m;Lbn/c;I)V", "w", "(Lcom/kakao/talk/db/model/chatlog/m;I)V", "autoDownload", "x", "(Lcom/kakao/talk/db/model/chatlog/m;IZ)V", "L", "count", "item", "isSendingLog", "P", "(ILzf/i0;Z)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "Landroid/view/ViewGroup;", "parent", "viewType", "J", "(Landroid/view/ViewGroup;I)Lbn/c;", "getItemCount", "I", "getItemViewType", "(I)I", "C", "Z", "G", "()Z", "D", "Lkotlin/jvm/functions/Function1;", "imageCount", "Lzf/i0;", "getItem", "()Lzf/i0;", "setItem", "(Lzf/i0;)V", "Lhp/t;", "Lhp/t;", "chatRoom", "Landroidx/recyclerview/widget/RecyclerView;", "attachedRecyclerView", "Lcom/kakao/talk/drawer/DrawerFeature;", "()Lcom/kakao/talk/drawer/DrawerFeature;", "drawerFeature", "K", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1728a extends RecyclerView.h<C1730c> {

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int L = 8;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final boolean isGridMode;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final boolean isChatThreadDetail;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final Function1<View, Unit> updateClickable;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public int imageCount;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public i0 item;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public boolean isSendingLog;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public C2730t chatRoom;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public RecyclerView attachedRecyclerView;

    /* JADX INFO: renamed from: bn.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: MultiPhotoAdapter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, d2 = {"Lbn/a$a;", "", "<init>", "()V", "", "position", "totalSize", "", "isGridMode", "isFirstImageLandscape", "Landroid/graphics/Rect;", "a", "(IIZZ)Landroid/graphics/Rect;", "TYPE_SQUARE", "I", "TYPE_RECTANGLE", "TYPE_CAROUSEL", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Rect a(int position, int totalSize, boolean isGridMode, boolean isFirstImageLandscape) {
            int i = (int) (Resources.getSystem().getDisplayMetrics().density * 14.0f);
            Rect rect = new Rect(0, 0, 0, 0);
            if (!isGridMode) {
                rect.top = i;
                rect.bottom = i;
                rect.left = i;
                rect.right = i;
                return rect;
            }
            if (totalSize != 3) {
                if (position == 0) {
                    rect.left = i;
                }
                if (totalSize == 2 || totalSize == 4) {
                    if (position == 1) {
                        rect.top = i;
                    }
                } else if (position == 2) {
                    rect.top = i;
                }
                if (totalSize % 3 == 0) {
                    if (position + 3 == totalSize) {
                        rect.right = i;
                    }
                } else if (position + 2 == totalSize) {
                    rect.right = i;
                }
                if (position + 1 == totalSize) {
                    rect.bottom = i;
                }
            } else if (isFirstImageLandscape) {
                if (position == 0) {
                    rect.left = i;
                    rect.top = i;
                    return rect;
                }
                if (position == 1) {
                    rect.right = i;
                    return rect;
                }
                if (position == 2) {
                    rect.bottom = i;
                    return rect;
                }
            } else {
                if (position == 0) {
                    rect.left = i;
                    rect.right = i;
                    return rect;
                }
                if (position == 1) {
                    rect.top = i;
                    return rect;
                }
                if (position == 2) {
                    rect.bottom = i;
                    return rect;
                }
            }
            return rect;
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: bn.a$b, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: MultiPhotoAdapter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.bubble.multiphoto.MultiPhotoAdapter$doDownLoad$1", f = "MultiPhotoAdapter.kt", l = {384}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ m E;
        public final /* synthetic */ int F;
        public final /* synthetic */ a G;
        public final /* synthetic */ File H;
        public final /* synthetic */ File I;
        public final /* synthetic */ boolean J;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(m mVar, int i, a aVar, File file, File file2, boolean z, Continuation<? super M> continuation) {
            super(2, continuation);
            this.E = mVar;
            this.F = i;
            this.G = aVar;
            this.H = file;
            this.I = file2;
            this.J = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C1728a.this.new M(this.E, this.F, this.G, this.H, this.I, this.J, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                d warehouseModuleUtils = C1728a.this.C().getWarehouseModuleUtils();
                m mVar = this.E;
                int i2 = this.F;
                this.C = 1;
                obj = warehouseModuleUtils.y(mVar, i2, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            Pair pair = (Pair) obj;
            n.a.p(this.G, f.NORMAL, this.H, this.I, ((Boolean) pair.c()).booleanValue(), ((Boolean) pair.d()).booleanValue(), new YK.c(this.E, this.F, this.J, (b) null));
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: bn.a$c */
    /* JADX INFO: compiled from: MultiPhotoAdapter.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00022\u000e\u0010\u0007\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"bn/a$c", "Lcom/squareup/picasso/f;", "", "a", "()V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "b", "(Ljava/lang/Exception;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements com.squareup.picasso.f {
        public final /* synthetic */ m b;
        public final /* synthetic */ C1730c c;
        public final /* synthetic */ int d;

        public c(m mVar, C1730c c1730c, int i) {
            this.b = mVar;
            this.c = c1730c;
            this.d = i;
        }

        public void a() {
            C1728a.this.R(this.b, this.c, this.d);
        }

        public void b(Exception e) {
            C1728a.this.R(this.b, this.c, this.d);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1728a(boolean z, boolean z2, Function1<? super View, Unit> function1) {
        this.isGridMode = z;
        this.isChatThreadDetail = z2;
        this.updateClickable = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DrawerFeature C() {
        return t.a().i();
    }

    public final Point A(int width, int height) {
        h hVar = h.a;
        Point pointX = hVar.x();
        return new Point(E(width, pointX.x, hVar.v()), E(height, pointX.y, hVar.u()));
    }

    public final int B() {
        i0 i0Var = this.item;
        Intrinsics.h(i0Var, "null cannot be cast to non-null type com.kakao.talk.db.model.chatlog.MultiPhotoChatLog");
        m mVar = (m) i0Var;
        int iG2 = mVar.G2();
        int i = 0;
        for (int i2 = 0; i2 < iG2; i2++) {
            Point pointG = h.a.g(mVar.M2(i2), mVar.D2(i2));
            int i3 = A(pointG.x, pointG.y).y;
            if (i <= i3) {
                i = i3;
            }
        }
        return i;
    }

    public final int E(int size, int max, int min) {
        return kotlin.ranges.b.h(min, kotlin.ranges.b.m(max, size));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Point F(int r6, boolean r7) {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1728a.F(int, boolean):android.graphics.Point");
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final boolean getIsGridMode() {
        return this.isGridMode;
    }

    public final void H(i0 logItem, C1730c holder, int position, Point targetSize) {
        if (!this.isSendingLog) {
            Intrinsics.h(logItem, "null cannot be cast to non-null type com.kakao.talk.db.model.chatlog.MultiPhotoChatLog");
            m mVar = (m) logItem;
            this.chatRoom = C2603J0.INSTANCE.j().d0(mVar.getChatRoomId());
            Do.a.b().k(ChatMediaUri.INSTANCE.d(mVar, position)).a().r(2131099885).p().t(targetSize.x, targetSize.y).n(holder.getImg(), new c(mVar, holder, position));
            return;
        }
        Intrinsics.h(logItem, "null cannot be cast to non-null type com.kakao.talk.manager.send.sending.ChatSendingLog");
        String strT0 = ((ChatSendingLog) logItem).t0(position);
        if (strT0 != null) {
            Do.a.b().l(new File(strT0)).a().t(targetSize.x, targetSize.y).r(2131099885).p().m(holder.getImg());
            return;
        }
        s50.h.e(holder.getImgExpired());
        holder.getImg().setImageResource(2131099885);
        holder.getImg().setForeground((Drawable) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBindViewHolder(ry0.C1730c r8, int r9) {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1728a.onBindViewHolder(bn.c, int):void");
    }

    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public C1730c onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.j(parent, "parent");
        MultiPhotoLayout multiPhotoLayoutInflate = LayoutInflater.from(parent.getContext()).inflate(2131558909, parent, false);
        Intrinsics.h(multiPhotoLayoutInflate, "null cannot be cast to non-null type com.kakao.talk.widget.MultiPhotoLayout");
        MultiPhotoLayout multiPhotoLayout = multiPhotoLayoutInflate;
        if (!this.isGridMode) {
            multiPhotoLayout.setTargetHeight(B());
        } else if (viewType == 1) {
            multiPhotoLayout.setTargetHeight(App.I.a().getResources().getDimensionPixelSize(2131165344));
        } else if (viewType == 2) {
            multiPhotoLayout.setTargetHeight(App.I.a().getResources().getDimensionPixelSize(2131165343));
        }
        return new C1730c(multiPhotoLayout);
    }

    public final void L(C1730c holder, int position) {
        View view = ((RecyclerView.F) holder).itemView;
        Intrinsics.i(view, "itemView");
        String str = s50.h.c(view, 2132026139) + ", ";
        if (holder.getCmtIndicator().getVisibility() == 0) {
            View view2 = ((RecyclerView.F) holder).itemView;
            Intrinsics.i(view2, "itemView");
            str = str + s50.h.c(view2, 2132026179) + ", ";
        }
        ((RecyclerView.F) holder).itemView.setContentDescription(str + (position + 1) + "/" + getImageCount());
    }

    public final void M(C1730c holder, int position) {
        if (this.isSendingLog) {
            s50.h.e(holder.getImgGif());
            s50.h.e(holder.getCmtIndicator());
            return;
        }
        i0 i0Var = this.item;
        Intrinsics.h(i0Var, "null cannot be cast to non-null type com.kakao.talk.db.model.chatlog.MultiPhotoChatLog");
        m mVar = (m) i0Var;
        s50.h.p(holder.getImgGif(), mVar.T2(position));
        s50.h.p(holder.getCmtIndicator(), mVar.N2(position));
    }

    public final void P(int count, i0 item, boolean isSendingLog) {
        Intrinsics.j(item, "item");
        this.imageCount = count;
        this.item = item;
        this.isSendingLog = isSendingLog;
        notifyDataSetChanged();
    }

    public final void R(m chatLog, C1730c holder, int position) {
        if (!chatLog.P2(position)) {
            holder.getImgExpired().setVisibility(8);
            holder.getImg().setForeground((Drawable) null);
            w(chatLog, position);
            return;
        }
        holder.getImgExpired().setVisibility(0);
        if (a1.a(chatLog.I2(position)) != null) {
            holder.getImg().setForeground(new ColorDrawable(D2.b.getColor(((RecyclerView.F) holder).itemView.getContext(), 2131099791)));
            holder.getImgExpired().setImageResource(2131231715);
        } else {
            holder.getImg().setForeground(new ColorDrawable(D2.b.getColor(((RecyclerView.F) holder).itemView.getContext(), 2131099886)));
            holder.getImgExpired().setImageResource(2131231714);
        }
    }

    /* JADX INFO: renamed from: getItemCount, reason: from getter */
    public int getImageCount() {
        return this.imageCount;
    }

    public int getItemViewType(int position) {
        if (!this.isGridMode) {
            return 3;
        }
        int i = this.imageCount;
        return (i == 2 || i == 3 || i == 4) ? 1 : 2;
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.j(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.attachedRecyclerView = recyclerView;
    }

    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.j(recyclerView, "recyclerView");
        this.attachedRecyclerView = null;
        super.onDetachedFromRecyclerView(recyclerView);
    }

    public final void w(m chatLog, int position) {
        if (chatLog.P2(position)) {
            return;
        }
        h50.b bVar = h50.b.a;
        if (bVar.i()) {
            HU.f fVar = HU.f.a;
            if (!fVar.W1() || !fVar.Y1() || fVar.Z1() * 1048576 <= chatLog.A2(position)) {
                return;
            }
        } else {
            if (!bVar.f()) {
                return;
            }
            HU.f fVar2 = HU.f.a;
            if (!fVar2.C() || !fVar2.E() || fVar2.F() * 1048576 <= chatLog.A2(position)) {
                return;
            }
        }
        if (O3.d(this.chatRoom)) {
            if (this.isChatThreadDetail) {
                Long lS1 = chatLog.s1();
                if (lS1 == null) {
                    return;
                }
                if (B.a.n0(chatLog.u(), chatLog.getId(), lS1.longValue(), Op.c.MultiPhoto) == null) {
                    return;
                }
            } else if (B.a.o0(chatLog.u(), chatLog.getId(), Op.c.MultiPhoto) == null) {
                return;
            }
            Mj.c cVarA = g.a.a(chatLog, position);
            if (cVarA.b() == MediaDownloadStatus.BEFORE_DOWNLOAD || cVarA.b() == MediaDownloadStatus.CANCELED) {
                x(chatLog, position, true);
            }
        }
    }

    public final void x(m chatLog, int position, boolean autoDownload) {
        if (chatLog.j().length() > 0) {
            i.d(N.a(d0.b().plus(Y40.b.a())), (CoroutineContext) null, (O) null, new M(chatLog, position, new a(chatLog.L2(position), chatLog.getChatRoomId(), chatLog.S0()), chatLog.y2(position), chatLog.I2(position), autoDownload, null), 3, (Object) null);
        }
    }
}
