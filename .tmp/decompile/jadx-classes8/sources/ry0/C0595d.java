package ry0;

import Bq.f;
import androidx.recyclerview.widget.j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Dq.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MediaStorePagingAdapter.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"LDq/d;", "Landroidx/recyclerview/widget/j$f;", "LBq/f;", "<init>", "()V", "oldItem", "newItem", "", "b", "(LBq/f;LBq/f;)Z", "a", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0595d extends j.f<f> {
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean areContentsTheSame(f oldItem, f newItem) {
        Intrinsics.j(oldItem, "oldItem");
        Intrinsics.j(newItem, "newItem");
        return Intrinsics.e(oldItem, newItem);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean areItemsTheSame(f oldItem, f newItem) {
        Intrinsics.j(oldItem, "oldItem");
        Intrinsics.j(newItem, "newItem");
        if ((oldItem instanceof f.Media) && (newItem instanceof f.Media)) {
            f.Media media = (f.Media) oldItem;
            f.Media media2 = (f.Media) newItem;
            if (media.getMediaItem().getId() == media2.getMediaItem().getId() && media.getMediaItem().getDateModified() == media2.getMediaItem().getDateModified()) {
                return true;
            }
        }
        if ((oldItem instanceof f.e) && (newItem instanceof f.e)) {
            return true;
        }
        if ((oldItem instanceof f.b) && (newItem instanceof f.b)) {
            return true;
        }
        return (oldItem instanceof f.d) && (newItem instanceof f.d);
    }
}
