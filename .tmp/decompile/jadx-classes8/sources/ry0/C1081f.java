package ry0;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import wx0.b;

/* JADX INFO: renamed from: Ur.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExponentialIntervalProvider.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0002\u000e\u000bB'\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"LUr/f;", "", "", "initialInterval", "maxInterval", "", "base", "<init>", "(JJF)V", "", "seq", "a", "(I)J", "J", "b", "c", "F", "d", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1081f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long initialInterval;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long maxInterval;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final float base;

    /* JADX INFO: renamed from: Ur.f$a */
    /* JADX INFO: compiled from: ExponentialIntervalProvider.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00002\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00002\b\b\u0001\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\f\u001a\u00020\u00002\b\b\u0001\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0016\u0010\b\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011R\u0016\u0010\u0013\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0012¨\u0006\u0014"}, d2 = {"LUr/f$a;", "", "<init>", "()V", "", "initialInterval", "b", "(J)LUr/f$a;", "maxInterval", "c", "", "multiplier", "d", "(F)LUr/f$a;", "LUr/f;", "a", "()LUr/f;", "J", "F", "base", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public long initialInterval = 100;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public long maxInterval = Long.MAX_VALUE;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public float base = 2.0f;

        public final C1081f a() {
            if (this.initialInterval <= 0 || this.maxInterval <= 0) {
                throw new IllegalStateException("An interval must be greater than 0");
            }
            if (this.base > 1.0f) {
                return new C1081f(this.initialInterval, this.maxInterval, this.base, null);
            }
            throw new IllegalStateException("A base must be greater than 1");
        }

        public final a b(long initialInterval) {
            this.initialInterval = initialInterval;
            return this;
        }

        public final a c(long maxInterval) {
            this.maxInterval = maxInterval;
            return this;
        }

        public final a d(@s.a(from = 1.0d, fromInclusive = false) float multiplier) {
            this.base = multiplier;
            return this;
        }
    }

    public /* synthetic */ C1081f(long j, long j2, float f, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, f);
    }

    public final long a(int seq) {
        return Math.min(this.maxInterval, b.f(this.initialInterval * Math.pow(this.base, seq)));
    }

    public C1081f(long j, long j2, @s.a(from = 1.0d, fromInclusive = false) float f) {
        this.initialInterval = j;
        this.maxInterval = j2;
        this.base = f;
    }
}
