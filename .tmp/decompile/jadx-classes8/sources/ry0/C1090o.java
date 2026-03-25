package ry0;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;

/* JADX INFO: renamed from: Ur.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReusableBufferedInputStream.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"LUr/o;", "Ljava/io/BufferedInputStream;", "", "size", "<init>", "(I)V", "Ljava/io/InputStream;", "in", "", "a", "(Ljava/io/InputStream;)V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1090o extends BufferedInputStream {
    public C1090o(int i) {
        super(null, i);
    }

    public final void a(InputStream in2) throws IOException {
        ((BufferedInputStream) this).markpos = -1;
        ((BufferedInputStream) this).pos = 0;
        ((BufferedInputStream) this).count = 0;
        ((BufferedInputStream) this).in = in2;
    }
}
