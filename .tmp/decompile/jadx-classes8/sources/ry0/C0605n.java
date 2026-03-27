package ry0;

import Bq.MediaPreviewItem;
import androidx.recyclerview.widget.j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Dq.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MediaSelectedPreviewAdapter.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"LDq/n;", "Landroidx/recyclerview/widget/j$f;", "LBq/b;", "<init>", "()V", "oldItem", "newItem", "", "b", "(LBq/b;LBq/b;)Z", "a", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0605n extends j.f<MediaPreviewItem> {
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean areContentsTheSame(MediaPreviewItem oldItem, MediaPreviewItem newItem) {
        Intrinsics.j(oldItem, "oldItem");
        Intrinsics.j(newItem, "newItem");
        return oldItem.getId() == newItem.getId() && Intrinsics.e(oldItem.getUri(), newItem.getUri());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean areItemsTheSame(MediaPreviewItem oldItem, MediaPreviewItem newItem) {
        Intrinsics.j(oldItem, "oldItem");
        Intrinsics.j(newItem, "newItem");
        return oldItem.getId() == newItem.getId();
    }
}
