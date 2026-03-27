package wq;

import Bq.MediaBucket;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: wq.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MediaStoreBucketEvent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lwq/b;", "", "c", "a", "b", "Lwq/b$a;", "Lwq/b$b;", "Lwq/b$c;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC3310b {

    /* JADX INFO: renamed from: wq.b$a */
    /* JADX INFO: compiled from: MediaStoreBucketEvent.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lwq/b$a;", "Lwq/b;", "LBq/a;", "currentBucket", "<init>", "(LBq/a;)V", "a", "LBq/a;", "()LBq/a;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements InterfaceC3310b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final MediaBucket currentBucket;

        public a(MediaBucket mediaBucket) {
            Intrinsics.j(mediaBucket, "currentBucket");
            this.currentBucket = mediaBucket;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final MediaBucket getCurrentBucket() {
            return this.currentBucket;
        }
    }

    /* JADX INFO: renamed from: wq.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MediaStoreBucketEvent.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lwq/b$b;", "Lwq/b;", "LBq/a;", "bucket", "<init>", "(LBq/a;)V", "a", "LBq/a;", "()LBq/a;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0504b implements InterfaceC3310b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final MediaBucket bucket;

        public C0504b(MediaBucket mediaBucket) {
            Intrinsics.j(mediaBucket, "bucket");
            this.bucket = mediaBucket;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final MediaBucket getBucket() {
            return this.bucket;
        }
    }

    /* JADX INFO: renamed from: wq.b$c */
    /* JADX INFO: compiled from: MediaStoreBucketEvent.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, d2 = {"Lwq/b$c;", "Lwq/b;", "", "LBq/a;", "bucketList", "<init>", "(Ljava/util/List;)V", "a", "Ljava/util/List;", "()Ljava/util/List;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements InterfaceC3310b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final List<MediaBucket> bucketList;

        public c(List<MediaBucket> list) {
            Intrinsics.j(list, "bucketList");
            this.bucketList = list;
        }

        public final List<MediaBucket> a() {
            return this.bucketList;
        }
    }
}
