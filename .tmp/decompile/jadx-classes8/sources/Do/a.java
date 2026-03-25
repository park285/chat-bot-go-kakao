package Do;

import android.annotation.SuppressLint;
import com.kakao.talk.application.App;
import com.squareup.picasso.g;
import com.squareup.picasso.i;
import com.squareup.picasso.q;
import com.squareup.picasso.x;

/* JADX INFO: compiled from: ChatPicasso.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public class a {

    @SuppressLint({"StaticFieldLeak"})
    public static volatile x a;
    public static volatile q b;

    public static void a() {
        if (b != null) {
            b.c();
        }
    }

    public static x b() {
        if (a == null) {
            synchronized (a.class) {
                try {
                    if (a == null) {
                        g gVar = new g();
                        b = new q(App.h());
                        a = new x.b(App.h()).d(gVar).a(new i(gVar)).g(b).b();
                    }
                } finally {
                }
            }
        }
        return a;
    }
}
