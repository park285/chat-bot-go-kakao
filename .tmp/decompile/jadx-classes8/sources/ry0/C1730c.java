package ry0;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.widget.RoundedImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: bn.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MultiPhotoAdapter.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010R\u0017\u0010\u001a\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001d\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u0017\u0010 \u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019¨\u0006!"}, d2 = {"Lbn/c;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/FrameLayout;", "C", "Landroid/widget/FrameLayout;", "p0", "()Landroid/widget/FrameLayout;", "content", "Lcom/kakao/talk/widget/RoundedImageView;", "D", "Lcom/kakao/talk/widget/RoundedImageView;", "u0", "()Lcom/kakao/talk/widget/RoundedImageView;", "img", "E", "q0", "foreground", "Landroid/widget/ImageView;", "F", "Landroid/widget/ImageView;", "v0", "()Landroid/widget/ImageView;", "imgExpired", "G", "w0", "imgGif", "H", "n0", "cmtIndicator", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1730c extends RecyclerView.F {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final FrameLayout content;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final RoundedImageView img;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final RoundedImageView foreground;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final ImageView imgExpired;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final ImageView imgGif;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final ImageView cmtIndicator;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1730c(View view) {
        super(view);
        Intrinsics.j(view, "itemView");
        View viewFindViewById = view.findViewById(2131362986);
        Intrinsics.i(viewFindViewById, "findViewById(...)");
        this.content = (FrameLayout) viewFindViewById;
        RoundedImageView roundedImageViewFindViewById = view.findViewById(2131367124);
        Intrinsics.i(roundedImageViewFindViewById, "findViewById(...)");
        this.img = roundedImageViewFindViewById;
        RoundedImageView roundedImageViewFindViewById2 = view.findViewById(2131363946);
        Intrinsics.i(roundedImageViewFindViewById2, "findViewById(...)");
        this.foreground = roundedImageViewFindViewById2;
        View viewFindViewById2 = view.findViewById(2131363592);
        Intrinsics.i(viewFindViewById2, "findViewById(...)");
        this.imgExpired = (ImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(2131364027);
        Intrinsics.i(viewFindViewById3, "findViewById(...)");
        this.imgGif = (ImageView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(2131362862);
        Intrinsics.i(viewFindViewById4, "findViewById(...)");
        this.cmtIndicator = (ImageView) viewFindViewById4;
    }

    /* JADX INFO: renamed from: n0, reason: from getter */
    public final ImageView getCmtIndicator() {
        return this.cmtIndicator;
    }

    /* JADX INFO: renamed from: p0, reason: from getter */
    public final FrameLayout getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: q0, reason: from getter */
    public final RoundedImageView getForeground() {
        return this.foreground;
    }

    /* JADX INFO: renamed from: u0, reason: from getter */
    public final RoundedImageView getImg() {
        return this.img;
    }

    /* JADX INFO: renamed from: v0, reason: from getter */
    public final ImageView getImgExpired() {
        return this.imgExpired;
    }

    /* JADX INFO: renamed from: w0, reason: from getter */
    public final ImageView getImgGif() {
        return this.imgGif;
    }
}
