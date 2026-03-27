package ry0;

import Bq.MediaBucket;
import Bq.MediaPreviewItem;
import Bq.MediaStoreImageItem;
import Bq.f;
import Cq.d;
import Cq.f;
import android.net.Uri;
import androidx.lifecycle.H;
import androidx.lifecycle.i0;
import androidx.lifecycle.j0;
import androidx.paging.g0;
import androidx.paging.h0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import rx0.a;
import ry0.O;
import uy0.B;
import uy0.C;
import uy0.G;
import uy0.I;
import uy0.Q;
import uy0.T;
import uy0.i;
import vq.EnumC3303a;
import wq.InterfaceC3309a;
import wq.InterfaceC3310b;
import wq.InterfaceC3311c;
import wq.d;
import wq.e;
import wq.f;
import wq.g;

/* JADX INFO: renamed from: Dq.X, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MediaStoreViewModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b'\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u000bH&¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\r2\b\b\u0002\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010%\u001a\u00020\r2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\b\b\u0002\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\r¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\r¢\u0006\u0004\b)\u0010(J\u000f\u0010*\u001a\u00020\rH\u0016¢\u0006\u0004\b*\u0010(J\u001f\u0010,\u001a\u00020\r2\u0006\u0010+\u001a\u00020#2\u0006\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\rH\u0016¢\u0006\u0004\b.\u0010(J\u000f\u0010/\u001a\u00020\rH\u0016¢\u0006\u0004\b/\u0010(J\u000f\u00100\u001a\u00020\rH\u0016¢\u0006\u0004\b0\u0010(J\u000f\u00101\u001a\u00020\rH\u0016¢\u0006\u0004\b1\u0010(J\u0015\u00104\u001a\u00020\r2\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J\u001d\u00106\u001a\u00020\r2\u0006\u0010+\u001a\u00020#2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b6\u0010-J\u0015\u00107\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b7\u0010\u000fJ\u0017\u00109\u001a\u00020\r2\u0006\u00108\u001a\u00020\u001fH\u0000¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\r¢\u0006\u0004\b;\u0010(J\r\u0010<\u001a\u00020\r¢\u0006\u0004\b<\u0010(J\u0015\u0010>\u001a\u00020\u00152\u0006\u00108\u001a\u00020=¢\u0006\u0004\b>\u0010?J\u0015\u0010@\u001a\u00020\r2\u0006\u00108\u001a\u00020\u001f¢\u0006\u0004\b@\u0010:J\u0015\u0010C\u001a\u00020\r2\u0006\u0010B\u001a\u00020A¢\u0006\u0004\bC\u0010DJ\u0015\u0010E\u001a\u00020\r2\u0006\u00108\u001a\u00020=¢\u0006\u0004\bE\u0010FJ\u0015\u0010G\u001a\u00020\u00152\u0006\u00108\u001a\u00020=¢\u0006\u0004\bG\u0010?J\u0015\u0010I\u001a\u00020\r2\u0006\u0010H\u001a\u00020\u0015¢\u0006\u0004\bI\u0010\u001aJ\u000f\u0010J\u001a\u00020\rH\u0014¢\u0006\u0004\bJ\u0010(R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020\u001b0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u001d\u0010X\u001a\b\u0012\u0004\u0012\u00020\u001b0S8\u0006¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR \u0010Z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00100O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010QR\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020[0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010QR\u001d\u0010`\u001a\b\u0012\u0004\u0012\u00020[0S8\u0006¢\u0006\f\n\u0004\b^\u0010U\u001a\u0004\b_\u0010WR(\u0010f\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0c\u0018\u00010b0a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u001a\u0010k\u001a\b\u0012\u0004\u0012\u00020h0g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u001d\u0010q\u001a\b\u0012\u0004\u0012\u00020h0l8\u0006¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010pR\u001a\u0010t\u001a\b\u0012\u0004\u0012\u00020r0g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010jR\u001d\u0010w\u001a\b\u0012\u0004\u0012\u00020r0l8\u0006¢\u0006\f\n\u0004\bu\u0010n\u001a\u0004\bv\u0010pR\u001a\u0010y\u001a\b\u0012\u0004\u0012\u00020A0g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010jR\u001d\u0010|\u001a\b\u0012\u0004\u0012\u00020A0l8\u0006¢\u0006\f\n\u0004\bz\u0010n\u001a\u0004\b{\u0010pR\u001a\u0010~\u001a\b\u0012\u0004\u0012\u0002020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010jR\u001e\u00103\u001a\b\u0012\u0004\u0012\u0002020l8\u0006¢\u0006\r\n\u0004\b\u007f\u0010n\u001a\u0005\b\u0080\u0001\u0010pR\u001c\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010eR#\u0010\u0088\u0001\u001a\t\u0012\u0004\u0012\u00020\u00150\u0083\u00018\u0006¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R#\u0010\u008b\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u000b0\u0089\u00010O8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008a\u0001\u0010QR&\u0010\u0011\u001a\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u000b0\u0089\u00010S8\u0006¢\u0006\u000e\n\u0005\b\u008c\u0001\u0010U\u001a\u0005\b\u008d\u0001\u0010WR.\u0010\u0094\u0001\u001a\u0014\u0012\u0004\u0012\u00020\u000b0\u008e\u0001j\t\u0012\u0004\u0012\u00020\u000b`\u008f\u00018\u0006¢\u0006\u0010\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R#\u0010\u0097\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0095\u00010\u00100O8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0096\u0001\u0010QR'\u0010\u009a\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0095\u00010\u00100S8\u0006¢\u0006\u000e\n\u0005\b\u0098\u0001\u0010U\u001a\u0005\b\u0099\u0001\u0010WR\u001e\u0010\u009e\u0001\u001a\t\u0012\u0004\u0012\u00020=0\u009b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R0\u0010¥\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u009f\u00010c0b8\u0006¢\u0006\u0017\n\u0006\b \u0001\u0010¡\u0001\u0012\u0005\b¤\u0001\u0010(\u001a\u0006\b¢\u0001\u0010£\u0001R\u0017\u0010¨\u0001\u001a\u00020#8@X\u0080\u0004¢\u0006\b\u001a\u0006\b¦\u0001\u0010§\u0001¨\u0006©\u0001"}, d2 = {"LDq/X;", "Landroidx/lifecycle/i0;", "", "Lwq/e;", "Lwq/g;", "LCq/d;", "getMediaBucketUseCase", "LCq/f;", "getMediaStorePagingSource", "<init>", "(LCq/d;LCq/f;)V", "LBq/d;", "item", "", "X2", "(LBq/d;)V", "", "selectedItems", "h3", "(Ljava/util/List;)V", "mediaItem", "", "q2", "(LBq/d;)Z", "force", "w2", "(Z)V", "LBq/a;", "mediaBucket", "W2", "(LBq/a;)V", "", "bucketId", "Landroidx/paging/g0;", "pagingConfig", "", "limitCount", "G2", "(JLandroidx/paging/g0;I)V", "U2", "()V", "T2", "P2", "mediaItemPosition", "R2", "(ILBq/d;)V", "o2", "p2", "M2", "Y2", "Lwq/a;", "alertEvent", "s2", "(Lwq/a;)V", "S2", "Z2", "id", "a3", "(J)V", "V2", "r2", "", "O2", "(Ljava/lang/String;)Z", "Q2", "Lwq/c;", "event", "f3", "(Lwq/c;)V", "n2", "(Ljava/lang/String;)V", "N2", "isEnabled", "e3", "onCleared", "C", "LCq/d;", "D", "LCq/f;", "Landroidx/lifecycle/M;", "E", "Landroidx/lifecycle/M;", "_currentBucket", "Landroidx/lifecycle/H;", "F", "Landroidx/lifecycle/H;", "A2", "()Landroidx/lifecycle/H;", "currentBucket", "G", "_mediaBucketList", "Lwq/b;", "H", "_bucketEvent", "I", "v2", "bucketEvent", "Luy0/C;", "Luy0/g;", "Landroidx/paging/h0;", "J", "Luy0/C;", "_mediaPagingData", "Luy0/B;", "Lwq/d;", "K", "Luy0/B;", "_itemEvent", "Luy0/G;", "L", "Luy0/G;", "E2", "()Luy0/G;", "itemEvent", "Lwq/f;", "M", "_itemUiEvent", "N", "F2", "itemUiEvent", "O", "_emptyViewEvent", "P", "C2", "emptyViewEvent", "Q", "_alertEvent", "R", "t2", "S", "_enablePreviewAnimation", "Luy0/Q;", "T", "Luy0/Q;", "D2", "()Luy0/Q;", "enablePreviewAnimation", "", "U", "_selectedItems", "V", "c", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "W", "Ljava/util/ArrayList;", "L2", "()Ljava/util/ArrayList;", "selectedItemList", "LBq/b;", "X", "_previewItems", "Y", "K2", "previewItems", "", "Z", "Ljava/util/Set;", "loadFailedMediaItems", "LBq/f;", "V0", "Luy0/g;", "I2", "()Luy0/g;", "getMediaPagingData$annotations", "mediaPagingData", "u2", "()I", "allMediaCount", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public abstract class AbstractC0571X extends i0 implements e, g {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final d getMediaBucketUseCase;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final f getMediaStorePagingSource;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final androidx.lifecycle.M<MediaBucket> _currentBucket;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final H<MediaBucket> currentBucket;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final androidx.lifecycle.M<List<MediaBucket>> _mediaBucketList;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final androidx.lifecycle.M<InterfaceC3310b> _bucketEvent;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final H<InterfaceC3310b> bucketEvent;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final C<uy0.g<h0<Bq.d>>> _mediaPagingData;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final B<wq.d> _itemEvent;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final G<wq.d> itemEvent;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final B<wq.f> _itemUiEvent;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public final G<wq.f> itemUiEvent;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public final B<InterfaceC3311c> _emptyViewEvent;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public final G<InterfaceC3311c> emptyViewEvent;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public final B<InterfaceC3309a> _alertEvent;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public final G<InterfaceC3309a> alertEvent;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public final C<Boolean> _enablePreviewAnimation;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public final Q<Boolean> enablePreviewAnimation;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public final androidx.lifecycle.M<List<Bq.d>> _selectedItems;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public final H<List<Bq.d>> selectedItems;

    /* JADX INFO: renamed from: V0, reason: from kotlin metadata */
    public final uy0.g<h0<Bq.f>> mediaPagingData;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public final ArrayList<Bq.d> selectedItemList;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    public final androidx.lifecycle.M<List<MediaPreviewItem>> _previewItems;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    public final H<List<MediaPreviewItem>> previewItems;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    public final Set<String> loadFailedMediaItems;

    /* JADX INFO: renamed from: Dq.X$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: MediaStoreViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.ui.MediaStoreViewModel$captureImage$1", f = "MediaStoreViewModel.kt", l = {178}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        public M(Continuation<? super M> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC0571X.this.new M(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                if (AbstractC0571X.this.L2().size() >= AbstractC0571X.this.H0().getMaxSelectCount()) {
                    AbstractC0571X.this.s2(new InterfaceC3309a.OverMaxSelectCount((int) AbstractC0571X.this.H0().getMaxSelectCount()));
                    return Unit.a;
                }
                B b = AbstractC0571X.this._itemEvent;
                d.a aVar = d.a.a;
                this.C = 1;
                if (b.emit(aVar, this) == objF) {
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

    /* JADX INFO: renamed from: Dq.X$b, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaStoreViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.ui.MediaStoreViewModel$captureVideo$1", f = "MediaStoreViewModel.kt", l = {188}, m = "invokeSuspend")
    public static final class C0572b extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        public C0572b(Continuation<? super C0572b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC0571X.this.new C0572b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                if (AbstractC0571X.this.L2().size() >= AbstractC0571X.this.H0().getMaxSelectCount()) {
                    AbstractC0571X.this.s2(new InterfaceC3309a.OverMaxSelectCount((int) AbstractC0571X.this.H0().getMaxSelectCount()));
                    return Unit.a;
                }
                B b = AbstractC0571X.this._itemEvent;
                d.b bVar = d.b.a;
                this.C = 1;
                if (b.emit(bVar, this) == objF) {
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

    /* JADX INFO: renamed from: Dq.X$c, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaStoreViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.ui.MediaStoreViewModel$clearSelection$1", f = "MediaStoreViewModel.kt", l = {294}, m = "invokeSuspend")
    public static final class C0573c extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        public C0573c(Continuation<? super C0573c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC0571X.this.new C0573c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                AbstractC0571X.this.L2().clear();
                AbstractC0571X.this._selectedItems.q(new ArrayList());
                B b = AbstractC0571X.this._itemUiEvent;
                f.a aVar = f.a.a;
                this.C = 1;
                if (b.emit(aVar, this) == objF) {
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

    /* JADX INFO: renamed from: Dq.X$d, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaStoreViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.ui.MediaStoreViewModel$emitAlertEvent$1", f = "MediaStoreViewModel.kt", l = {206}, m = "invokeSuspend")
    public static final class C0574d extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ InterfaceC3309a E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0574d(InterfaceC3309a interfaceC3309a, Continuation<? super C0574d> continuation) {
            super(2, continuation);
            this.E = interfaceC3309a;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC0571X.this.new C0574d(this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                B b = AbstractC0571X.this._alertEvent;
                InterfaceC3309a interfaceC3309a = this.E;
                this.C = 1;
                if (b.emit(interfaceC3309a, this) == objF) {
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

    /* JADX INFO: renamed from: Dq.X$e, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaStoreViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.ui.MediaStoreViewModel$getBucketList$1", f = "MediaStoreViewModel.kt", l = {95}, m = "invokeSuspend")
    public static final class C0575e extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ boolean D;
        public final /* synthetic */ AbstractC0571X E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0575e(boolean z, AbstractC0571X abstractC0571X, Continuation<? super C0575e> continuation) {
            super(2, continuation);
            this.D = z;
            this.E = abstractC0571X;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0575e(this.D, this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            List listEmptyList;
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                if (!this.D) {
                    listEmptyList = (List) this.E._mediaBucketList.e();
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    this.E._mediaBucketList.q(listEmptyList);
                    this.E._bucketEvent.q(new InterfaceC3310b.c(listEmptyList));
                    return Unit.a;
                }
                Cq.d dVar = this.E.getMediaBucketUseCase;
                List<EnumC3303a> listR0 = this.E.R0();
                this.C = 1;
                obj = dVar.j(listR0, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            listEmptyList = (List) obj;
            this.E._mediaBucketList.q(listEmptyList);
            this.E._bucketEvent.q(new InterfaceC3310b.c(listEmptyList));
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Dq.X$f, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaStoreViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.ui.MediaStoreViewModel$getMediaList$1", f = "MediaStoreViewModel.kt", l = {120}, m = "invokeSuspend")
    public static final class C0576f extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public Object C;
        public int D;
        public final /* synthetic */ long F;
        public final /* synthetic */ g0 G;
        public final /* synthetic */ int H;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0576f(long j, g0 g0Var, int i, Continuation<? super C0576f> continuation) {
            super(2, continuation);
            this.F = j;
            this.G = g0Var;
            this.H = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC0571X.this.new C0576f(this.F, this.G, this.H, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            C0576f c0576f;
            C c;
            Object objF = a.f();
            int i = this.D;
            if (i == 0) {
                ResultKt.b(obj);
                C c2 = AbstractC0571X.this._mediaPagingData;
                Cq.f fVar = AbstractC0571X.this.getMediaStorePagingSource;
                long j = this.F;
                List<EnumC3303a> listR0 = AbstractC0571X.this.R0();
                g0 g0Var = this.G;
                boolean zE1 = AbstractC0571X.this.e1();
                int i2 = this.H;
                this.C = c2;
                this.D = 1;
                c0576f = this;
                Object objH = fVar.h(j, listR0, g0Var, zE1, i2, c0576f);
                if (objH == objF) {
                    return objF;
                }
                c = c2;
                obj = objH;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c = (C) this.C;
                ResultKt.b(obj);
                c0576f = this;
            }
            c.setValue(androidx.paging.h.a((uy0.g) obj, j0.a(AbstractC0571X.this)));
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Dq.X$g, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaStoreViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.ui.MediaStoreViewModel$goToSetting$1", f = "MediaStoreViewModel.kt", l = {194}, m = "invokeSuspend")
    public static final class C0577g extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        public C0577g(Continuation<? super C0577g> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC0571X.this.new C0577g(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                B b = AbstractC0571X.this._itemEvent;
                d.C0505d c0505d = d.C0505d.a;
                this.C = 1;
                if (b.emit(c0505d, this) == objF) {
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

    /* JADX INFO: renamed from: Dq.X$h */
    /* JADX INFO: compiled from: MediaStoreViewModel.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LBq/d;", "item", "LBq/f$c;", "<anonymous>", "(LBq/d;)LBq/f$c;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.ui.MediaStoreViewModel$mediaPagingData$2$1", f = "MediaStoreViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class h extends SuspendLambda implements Function2<Bq.d, Continuation<? super f.Media>, Object> {
        public int C;
        public /* synthetic */ Object D;

        public h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Bq.d dVar, Continuation<? super f.Media> continuation) {
            return create(dVar, continuation).invokeSuspend(Unit.a);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h hVar = new h(continuation);
            hVar.D = obj;
            return hVar;
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            return new f.Media((Bq.d) this.D);
        }
    }

    /* JADX INFO: renamed from: Dq.X$i, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaStoreViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.ui.MediaStoreViewModel$onCameraClick$1", f = "MediaStoreViewModel.kt", l = {162}, m = "invokeSuspend")
    public static final class C0578i extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        public C0578i(Continuation<? super C0578i> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC0571X.this.new C0578i(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                if (AbstractC0571X.this.L2().size() >= AbstractC0571X.this.H0().getMaxSelectCount()) {
                    AbstractC0571X.this.s2(new InterfaceC3309a.OverMaxSelectCount((int) AbstractC0571X.this.H0().getMaxSelectCount()));
                    return Unit.a;
                }
                B b = AbstractC0571X.this._itemEvent;
                d.c cVar = d.c.a;
                this.C = 1;
                if (b.emit(cVar, this) == objF) {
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

    /* JADX INFO: renamed from: Dq.X$j, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaStoreViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.ui.MediaStoreViewModel$onEditComplete$1", f = "MediaStoreViewModel.kt", l = {304}, m = "invokeSuspend")
    public static final class C0579j extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ long E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0579j(long j, Continuation<? super C0579j> continuation) {
            super(2, continuation);
            this.E = j;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC0571X.this.new C0579j(this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                B b = AbstractC0571X.this._itemUiEvent;
                f.b bVar = new f.b(this.E);
                this.C = 1;
                if (b.emit(bVar, this) == objF) {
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

    /* JADX INFO: renamed from: Dq.X$k, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaStoreViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.ui.MediaStoreViewModel$onItemClick$1", f = "MediaStoreViewModel.kt", l = {168}, m = "invokeSuspend")
    public static final class C0580k extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ int E;
        public final /* synthetic */ Bq.d F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0580k(int i, Bq.d dVar, Continuation<? super C0580k> continuation) {
            super(2, continuation);
            this.E = i;
            this.F = dVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC0571X.this.new C0580k(this.E, this.F, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                B b = AbstractC0571X.this._itemEvent;
                d.ShowDetail showDetail = new d.ShowDetail(this.E, this.F);
                this.C = 1;
                if (b.emit(showDetail, this) == objF) {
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

    /* JADX INFO: renamed from: Dq.X$l, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaStoreViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.ui.MediaStoreViewModel$onItemSelect$1", f = "MediaStoreViewModel.kt", l = {212}, m = "invokeSuspend")
    public static final class C0581l extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ int E;
        public final /* synthetic */ Bq.d F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0581l(int i, Bq.d dVar, Continuation<? super C0581l> continuation) {
            super(2, continuation);
            this.E = i;
            this.F = dVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC0571X.this.new C0581l(this.E, this.F, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                B b = AbstractC0571X.this._itemEvent;
                d.SelectItem selectItem = new d.SelectItem(this.E, this.F);
                this.C = 1;
                if (b.emit(selectItem, this) == objF) {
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

    /* JADX INFO: renamed from: Dq.X$m, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaStoreViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.ui.MediaStoreViewModel$refreshCurrentBucket$1", f = "MediaStoreViewModel.kt", l = {150}, m = "invokeSuspend")
    public static final class C0582m extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public Object C;
        public int D;

        public C0582m(Continuation<? super C0582m> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC0571X.this.new C0582m(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            AbstractC0571X abstractC0571X;
            Object objF = a.f();
            int i = this.D;
            if (i == 0) {
                ResultKt.b(obj);
                if (((MediaBucket) AbstractC0571X.this.A2().e()) != null) {
                    AbstractC0571X abstractC0571X2 = AbstractC0571X.this;
                    Cq.d dVar = abstractC0571X2.getMediaBucketUseCase;
                    List<EnumC3303a> listR0 = abstractC0571X2.R0();
                    this.C = abstractC0571X2;
                    this.D = 1;
                    Object objJ = dVar.j(listR0, this);
                    if (objJ == objF) {
                        return objF;
                    }
                    obj = objJ;
                    abstractC0571X = abstractC0571X2;
                }
                return Unit.a;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            abstractC0571X = (AbstractC0571X) this.C;
            ResultKt.b(obj);
            abstractC0571X._bucketEvent.q(new InterfaceC3310b.c((List) obj));
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Dq.X$n, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaStoreViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.ui.MediaStoreViewModel$refreshSelectedItems$1", f = "MediaStoreViewModel.kt", l = {}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class C0583n extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        public C0583n(Continuation<? super C0583n> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC0571X.this.new C0583n(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            ArrayList arrayList = new ArrayList();
            ArrayList<Bq.d> arrayListL2 = AbstractC0571X.this.L2();
            AbstractC0571X abstractC0571X = AbstractC0571X.this;
            for (Bq.d dVar : arrayListL2) {
                if (!abstractC0571X.getMediaStorePagingSource.getMediaStoreDataSource().g(dVar)) {
                    arrayList.add(dVar);
                }
            }
            AbstractC0571X abstractC0571X2 = AbstractC0571X.this;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                abstractC0571X2.a3(((Bq.d) it.next()).getId());
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Dq.X$o, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaStoreViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.ui.MediaStoreViewModel$selectItem$1", f = "MediaStoreViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class C0584o extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        public C0584o(Continuation<? super C0584o> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC0571X.this.new C0584o(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            AbstractC0571X.this.s2(new InterfaceC3309a.OverMaxSelectCount((int) AbstractC0571X.this.H0().getMaxSelectCount()));
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Dq.X$p, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaStoreViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.ui.MediaStoreViewModel$selectItem$2", f = "MediaStoreViewModel.kt", l = {238}, m = "invokeSuspend")
    public static final class C0585p extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ Bq.d E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0585p(Bq.d dVar, Continuation<? super C0585p> continuation) {
            super(2, continuation);
            this.E = dVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC0571X.this.new C0585p(this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                B b = AbstractC0571X.this._itemUiEvent;
                f.d dVar = new f.d(this.E.getId());
                this.C = 1;
                if (b.emit(dVar, this) == objF) {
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

    /* JADX INFO: renamed from: Dq.X$q, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaStoreViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.ui.MediaStoreViewModel$selectMore$1", f = "MediaStoreViewModel.kt", l = {200}, m = "invokeSuspend")
    public static final class C0586q extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        public C0586q(Continuation<? super C0586q> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC0571X.this.new C0586q(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                B b = AbstractC0571X.this._itemEvent;
                d.f fVar = d.f.a;
                this.C = 1;
                if (b.emit(fVar, this) == objF) {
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

    /* JADX INFO: renamed from: Dq.X$r */
    /* JADX INFO: compiled from: Merge.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, d2 = {"R", "T", "Luy0/h;", "it", "", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.ui.MediaStoreViewModel$special$$inlined$flatMapLatest$1", f = "MediaStoreViewModel.kt", l = {189}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class r extends SuspendLambda implements Function3<uy0.h<? super h0<Bq.d>>, uy0.g<? extends h0<Bq.d>>, Continuation<? super Unit>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public /* synthetic */ Object E;

        public r(Continuation continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(uy0.h<? super h0<Bq.d>> hVar, uy0.g<? extends h0<Bq.d>> gVar, Continuation<? super Unit> continuation) {
            r rVar = new r(continuation);
            rVar.D = hVar;
            rVar.E = gVar;
            return rVar.invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                uy0.h hVar = (uy0.h) this.D;
                uy0.g gVarC = (uy0.g) this.E;
                if (gVarC == null) {
                    gVarC = i.C();
                }
                this.C = 1;
                if (i.B(hVar, gVarC, this) == objF) {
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
    }

    /* JADX INFO: renamed from: Dq.X$s */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class s implements uy0.g<h0<Bq.f>> {
        public final /* synthetic */ uy0.g C;

        /* JADX INFO: renamed from: Dq.X$s$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements uy0.h {
            public final /* synthetic */ uy0.h C;

            /* JADX INFO: renamed from: Dq.X$s$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.core.media.ui.MediaStoreViewModel$special$$inlined$map$1$2", f = "MediaStoreViewModel.kt", l = {50}, m = "emit")
            public static final class C0011a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0011a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(uy0.h hVar) {
                this.C = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof ry0.AbstractC0571X.s.a.C0011a
                    if (r0 == 0) goto L13
                    r0 = r6
                    Dq.X$s$a$a r0 = (ry0.AbstractC0571X.s.a.C0011a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    Dq.X$s$a$a r0 = new Dq.X$s$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r6)
                    goto L50
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.b(r6)
                    uy0.h r4 = r4.C
                    androidx.paging.h0 r5 = (androidx.paging.h0) r5
                    Dq.X$h r6 = new Dq.X$h
                    r2 = 0
                    r6.<init>(r2)
                    androidx.paging.h0 r5 = androidx.paging.l0.h(r5, r6)
                    java.lang.String r6 = "null cannot be cast to non-null type androidx.paging.PagingData<com.kakao.talk.core.media.domain.model.MediaStoreViewType>"
                    kotlin.jvm.internal.Intrinsics.h(r5, r6)
                    r0.D = r3
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L50
                    return r1
                L50:
                    kotlin.Unit r4 = kotlin.Unit.a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.AbstractC0571X.s.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public s(uy0.g gVar) {
            this.C = gVar;
        }

        public Object collect(uy0.h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: renamed from: Dq.X$t, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaStoreViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.ui.MediaStoreViewModel$unselectItem$2", f = "MediaStoreViewModel.kt", l = {252, 255}, m = "invokeSuspend")
    public static final class C0587t extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ long E;
        public final /* synthetic */ int F;
        public final /* synthetic */ int G;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0587t(long j, int i, int i2, Continuation<? super C0587t> continuation) {
            super(2, continuation);
            this.E = j;
            this.F = i;
            this.G = i2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC0571X.this.new C0587t(this.E, this.F, this.G, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0052, code lost:
        
            if (r7.emit(r1, r6) == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = rx0.a.f()
                int r1 = r6.C
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.b(r7)
                goto L55
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                kotlin.ResultKt.b(r7)
                goto L37
            L1e:
                kotlin.ResultKt.b(r7)
                Dq.X r7 = ry0.AbstractC0571X.this
                uy0.B r7 = ry0.AbstractC0571X.i2(r7)
                wq.f$d r1 = new wq.f$d
                long r4 = r6.E
                r1.<init>(r4)
                r6.C = r3
                java.lang.Object r7 = r7.emit(r1, r6)
                if (r7 != r0) goto L37
                goto L54
            L37:
                Dq.X r7 = ry0.AbstractC0571X.this
                uy0.B r7 = ry0.AbstractC0571X.i2(r7)
                wq.f$c r1 = new wq.f$c
                int r3 = r6.F
                int r4 = r6.G
                Dq.X r5 = ry0.AbstractC0571X.this
                java.util.ArrayList r5 = r5.L2()
                r1.<init>(r3, r4, r5)
                r6.C = r2
                java.lang.Object r6 = r7.emit(r1, r6)
                if (r6 != r0) goto L55
            L54:
                return r0
            L55:
                kotlin.Unit r6 = kotlin.Unit.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.AbstractC0571X.C0587t.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Dq.X$u, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaStoreViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.ui.MediaStoreViewModel$updateEmptyViewEvent$1", f = "MediaStoreViewModel.kt", l = {310}, m = "invokeSuspend")
    public static final class C0588u extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ InterfaceC3311c E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0588u(InterfaceC3311c interfaceC3311c, Continuation<? super C0588u> continuation) {
            super(2, continuation);
            this.E = interfaceC3311c;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC0571X.this.new C0588u(this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                B b = AbstractC0571X.this._emptyViewEvent;
                InterfaceC3311c interfaceC3311c = this.E;
                this.C = 1;
                if (b.emit(interfaceC3311c, this) == objF) {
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

    /* JADX INFO: renamed from: Dq.X$v, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaStoreViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.ui.MediaStoreViewModel$updatePreviewList$1", f = "MediaStoreViewModel.kt", l = {}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class C0589v extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ List<Bq.d> E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0589v(List<? extends Bq.d> list, Continuation<? super C0589v> continuation) {
            super(2, continuation);
            this.E = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC0571X.this.new C0589v(this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Boolean isGif;
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            androidx.lifecycle.M m = AbstractC0571X.this._previewItems;
            List<Bq.d> list = this.E;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (Bq.d dVar : list) {
                long id = dVar.getId();
                Bq.g mediaType = dVar.getMediaType();
                Uri uriK = dVar.k();
                long dateModified = dVar.getDateModified();
                boolean zBooleanValue = false;
                if ((dVar instanceof MediaStoreImageItem) && (isGif = ((MediaStoreImageItem) dVar).getIsGif()) != null) {
                    zBooleanValue = isGif.booleanValue();
                }
                arrayList.add(new MediaPreviewItem(id, mediaType, uriK, dateModified, false, zBooleanValue));
            }
            m.q(arrayList);
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    public AbstractC0571X(Cq.d dVar, Cq.f fVar) {
        Intrinsics.j(dVar, "getMediaBucketUseCase");
        Intrinsics.j(fVar, "getMediaStorePagingSource");
        this.getMediaBucketUseCase = dVar;
        this.getMediaStorePagingSource = fVar;
        androidx.lifecycle.M<MediaBucket> m = new androidx.lifecycle.M<>();
        this._currentBucket = m;
        this.currentBucket = m;
        this._mediaBucketList = new androidx.lifecycle.M<>();
        androidx.lifecycle.M<InterfaceC3310b> m2 = new androidx.lifecycle.M<>();
        this._bucketEvent = m2;
        this.bucketEvent = m2;
        C<uy0.g<h0<Bq.d>>> cA = T.a((Object) null);
        this._mediaPagingData = cA;
        B<wq.d> b = I.b(0, 0, (ty0.a) null, 7, (Object) null);
        this._itemEvent = b;
        this.itemEvent = i.c(b);
        B<wq.f> b2 = I.b(0, 0, (ty0.a) null, 7, (Object) null);
        this._itemUiEvent = b2;
        this.itemUiEvent = i.c(b2);
        B<InterfaceC3311c> b3 = I.b(0, 0, (ty0.a) null, 7, (Object) null);
        this._emptyViewEvent = b3;
        this.emptyViewEvent = i.c(b3);
        B<InterfaceC3309a> b4 = I.b(0, 0, (ty0.a) null, 7, (Object) null);
        this._alertEvent = b4;
        this.alertEvent = i.c(b4);
        C<Boolean> cA2 = T.a(Boolean.FALSE);
        this._enablePreviewAnimation = cA2;
        this.enablePreviewAnimation = cA2;
        androidx.lifecycle.M<List<Bq.d>> m3 = new androidx.lifecycle.M<>(new ArrayList());
        this._selectedItems = m3;
        this.selectedItems = m3;
        this.selectedItemList = new ArrayList<>();
        androidx.lifecycle.M<List<MediaPreviewItem>> m4 = new androidx.lifecycle.M<>(CollectionsKt.emptyList());
        this._previewItems = m4;
        this.previewItems = m4;
        this.loadFailedMediaItems = new HashSet();
        this.mediaPagingData = new s(i.y0(cA, new r(null)));
    }

    public static /* synthetic */ void H2(AbstractC0571X abstractC0571X, long j, g0 g0Var, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMediaList");
        }
        if ((i2 & 1) != 0) {
            j = Long.MIN_VALUE;
        }
        if ((i2 & 2) != 0) {
            g0Var = null;
        }
        if ((i2 & 4) != 0) {
            i = Integer.MAX_VALUE;
        }
        abstractC0571X.G2(j, g0Var, i);
    }

    public static final boolean b3(long j, Bq.d dVar) {
        Intrinsics.j(dVar, "it");
        return dVar.getId() == j;
    }

    public static final boolean d3(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static /* synthetic */ void x2(AbstractC0571X abstractC0571X, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getBucketList");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        abstractC0571X.w2(z);
    }

    public final H<MediaBucket> A2() {
        return this.currentBucket;
    }

    public final G<InterfaceC3311c> C2() {
        return this.emptyViewEvent;
    }

    public final Q<Boolean> D2() {
        return this.enablePreviewAnimation;
    }

    public final G<wq.d> E2() {
        return this.itemEvent;
    }

    public final G<wq.f> F2() {
        return this.itemUiEvent;
    }

    public final void G2(long bucketId, g0 pagingConfig, int limitCount) {
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new C0576f(bucketId, pagingConfig, limitCount, null), 3, (Object) null);
    }

    public final uy0.g<h0<Bq.f>> I2() {
        return this.mediaPagingData;
    }

    public final H<List<MediaPreviewItem>> K2() {
        return this.previewItems;
    }

    public final ArrayList<Bq.d> L2() {
        return this.selectedItemList;
    }

    public void M2() {
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new C0577g(null), 3, (Object) null);
    }

    public final boolean N2(String id) {
        Intrinsics.j(id, "id");
        return this.loadFailedMediaItems.contains(id);
    }

    public final boolean O2(String id) {
        Object next;
        Intrinsics.j(id, "id");
        Iterator<T> it = this.selectedItemList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.e(String.valueOf(((Bq.d) next).getId()), id)) {
                break;
            }
        }
        return next != null;
    }

    public void P2() {
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new C0578i(null), 3, (Object) null);
    }

    public final void Q2(long id) {
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new C0579j(id, null), 3, (Object) null);
    }

    public void R2(int mediaItemPosition, Bq.d mediaItem) {
        Intrinsics.j(mediaItem, "mediaItem");
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new C0580k(mediaItemPosition, mediaItem, null), 3, (Object) null);
    }

    public final void S2(int mediaItemPosition, Bq.d item) {
        Intrinsics.j(item, "item");
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new C0581l(mediaItemPosition, item, null), 3, (Object) null);
    }

    public final void T2() {
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new C0582m(null), 3, (Object) null);
    }

    public final void U2() {
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new C0583n(null), 3, (Object) null);
    }

    public final void V2() {
        h3(this.selectedItemList);
        this._selectedItems.q(this.selectedItemList);
    }

    public final void W2(MediaBucket mediaBucket) {
        Intrinsics.j(mediaBucket, "mediaBucket");
        if (Intrinsics.e(this.currentBucket.e(), mediaBucket)) {
            this._bucketEvent.q(new InterfaceC3310b.C0504b(mediaBucket));
        } else {
            this._currentBucket.q(mediaBucket);
            this._bucketEvent.q(new InterfaceC3310b.a(mediaBucket));
        }
    }

    public final void X2(Bq.d item) {
        if (this.selectedItemList.size() >= H0().getMaxSelectCount()) {
            i.d(j0.a(this), (CoroutineContext) null, (O) null, new C0584o(null), 3, (Object) null);
        } else if (q2(item)) {
            this.selectedItemList.add(item);
            i.d(j0.a(this), (CoroutineContext) null, (O) null, new C0585p(item, null), 3, (Object) null);
            h3(this.selectedItemList);
            this._selectedItems.q(this.selectedItemList);
        }
    }

    public void Y2() {
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new C0586q(null), 3, (Object) null);
    }

    public final void Z2(Bq.d item) {
        Intrinsics.j(item, "item");
        if (O2(String.valueOf(item.getId()))) {
            a3(item.getId());
        } else {
            X2(item);
        }
    }

    public final void a3(final long id) {
        Iterator<Bq.d> it = this.selectedItemList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (it.next().getId() == id) {
                break;
            } else {
                i++;
            }
        }
        int i2 = i;
        int size = this.selectedItemList.size() - 1;
        ArrayList<Bq.d> arrayList = this.selectedItemList;
        final Function1 function1 = new Function1() { // from class: Dq.V
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AbstractC0571X.b3(id, (Bq.d) obj));
            }
        };
        arrayList.removeIf(new Predicate() { // from class: Dq.W
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return AbstractC0571X.d3(function1, obj);
            }
        });
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new C0587t(id, i2, size, null), 3, (Object) null);
        h3(this.selectedItemList);
        this._selectedItems.q(this.selectedItemList);
    }

    public final H<List<Bq.d>> c() {
        return this.selectedItems;
    }

    public final void e3(boolean isEnabled) {
        this._enablePreviewAnimation.setValue(Boolean.valueOf(isEnabled));
    }

    public final void f3(InterfaceC3311c event) {
        Intrinsics.j(event, "event");
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new C0588u(event, null), 3, (Object) null);
    }

    public final void h3(List<? extends Bq.d> selectedItems) {
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new C0589v(selectedItems, null), 3, (Object) null);
    }

    public final void n2(String id) {
        Intrinsics.j(id, "id");
        this.loadFailedMediaItems.add(id);
    }

    public void o2() {
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new M(null), 3, (Object) null);
    }

    public void onCleared() {
        super.onCleared();
        this.getMediaBucketUseCase.e();
        this.getMediaStorePagingSource.c();
        this.loadFailedMediaItems.clear();
    }

    public void p2() {
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new C0572b(null), 3, (Object) null);
    }

    public abstract boolean q2(Bq.d mediaItem);

    public final void r2() {
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new C0573c(null), 3, (Object) null);
    }

    public final void s2(InterfaceC3309a alertEvent) {
        Intrinsics.j(alertEvent, "alertEvent");
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new C0574d(alertEvent, null), 3, (Object) null);
    }

    public final G<InterfaceC3309a> t2() {
        return this.alertEvent;
    }

    public final int u2() {
        return this.getMediaStorePagingSource.getAllMediaCount();
    }

    public final H<InterfaceC3310b> v2() {
        return this.bucketEvent;
    }

    public final void w2(boolean force) {
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new C0575e(force, this, null), 3, (Object) null);
    }
}
