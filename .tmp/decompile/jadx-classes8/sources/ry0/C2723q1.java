package ry0;

import com.kakao.talk.chatroom.ChatLastMessageAttachment;
import com.kakao.talk.plusfriend.model.PlusFriendBotKeyboard;
import e50.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import jp.EnumC2845c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: hp.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: VField.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\bA\n\u0002\u0010!\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\bB\b\u0007\u0018\u0000 Ø\u00012\u00020\u0001:\u0001(B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0013¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u0013¢\u0006\u0004\b\u001e\u0010\u001cJ\r\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\b¢\u0006\u0004\b!\u0010 J\u0015\u0010#\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u0013¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u0013¢\u0006\u0004\b%\u0010\u001cJ\r\u0010&\u001a\u00020\b¢\u0006\u0004\b&\u0010 J\u0015\u0010'\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u0013¢\u0006\u0004\b'\u0010$J\u0015\u0010(\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u0013¢\u0006\u0004\b(\u0010\u001cJ\r\u0010)\u001a\u00020\b¢\u0006\u0004\b)\u0010 J\r\u0010*\u001a\u00020\b¢\u0006\u0004\b*\u0010 J\r\u0010+\u001a\u00020\r¢\u0006\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010.R\u0011\u00102\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b0\u00101R$\u00107\u001a\u00020\r2\u0006\u00103\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b4\u0010,\"\u0004\b5\u00106R$\u0010:\u001a\u00020\r2\u0006\u00103\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b8\u0010,\"\u0004\b9\u00106R$\u0010>\u001a\u00020\u00022\u0006\u0010;\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b<\u00101\"\u0004\b=\u0010\u0005R$\u0010A\u001a\u00020\r2\u0006\u00103\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b?\u0010,\"\u0004\b@\u00106R$\u0010D\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bB\u0010,\"\u0004\bC\u00106R$\u0010G\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bE\u0010,\"\u0004\bF\u00106R$\u0010K\u001a\u00020\r2\u0006\u0010H\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bI\u0010,\"\u0004\bJ\u00106R$\u0010L\u001a\u00020\u00132\u0006\u0010L\u001a\u00020\u00138F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bM\u0010N\"\u0004\bO\u0010\u001cR(\u0010P\u001a\u0004\u0018\u00010\u00022\b\u0010P\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bQ\u00101\"\u0004\bR\u0010\u0005R$\u0010V\u001a\u00020\r2\u0006\u0010S\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bT\u0010,\"\u0004\bU\u00106R(\u0010Y\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bW\u00101\"\u0004\bX\u0010\u0005R$\u0010[\u001a\u00020Z2\u0006\u0010[\u001a\u00020Z8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R$\u0010c\u001a\u00020\u00132\u0006\u0010`\u001a\u00020\u00138F@FX\u0086\u000e¢\u0006\f\u001a\u0004\ba\u0010N\"\u0004\bb\u0010\u001cR$\u0010g\u001a\u00020\u00132\u0006\u0010d\u001a\u00020\u00138F@FX\u0086\u000e¢\u0006\f\u001a\u0004\be\u0010N\"\u0004\bf\u0010\u001cR$\u0010k\u001a\u00020\u00132\u0006\u0010h\u001a\u00020\u00138F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bi\u0010N\"\u0004\bj\u0010\u001cR$\u0010n\u001a\u00020\u00132\u0006\u0010h\u001a\u00020\u00138F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bl\u0010N\"\u0004\bm\u0010\u001cR$\u0010q\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00138F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bo\u0010N\"\u0004\bp\u0010\u001cR$\u0010u\u001a\u00020\r2\u0006\u0010r\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bs\u0010,\"\u0004\bt\u00106R$\u0010x\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bv\u0010,\"\u0004\bw\u00106R$\u0010{\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\by\u0010,\"\u0004\bz\u00106R$\u0010~\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b|\u0010,\"\u0004\b}\u00106R&\u0010\u0081\u0001\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\r\u001a\u0004\b\u007f\u0010,\"\u0005\b\u0080\u0001\u00106R'\u0010\u0084\u0001\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0082\u0001\u0010,\"\u0005\b\u0083\u0001\u00106R'\u0010\u0087\u0001\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00138F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0085\u0001\u0010N\"\u0005\b\u0086\u0001\u0010\u001cR'\u0010\u008a\u0001\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0088\u0001\u0010,\"\u0005\b\u0089\u0001\u00106R'\u0010\u008d\u0001\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u008b\u0001\u0010,\"\u0005\b\u008c\u0001\u00106R'\u0010\u0090\u0001\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u008e\u0001\u0010,\"\u0005\b\u008f\u0001\u00106R'\u0010\u0093\u0001\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0091\u0001\u0010,\"\u0005\b\u0092\u0001\u00106R\u0016\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00168F¢\u0006\b\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0013\u0010\u0098\u0001\u001a\u00020\u00138F¢\u0006\u0007\u001a\u0005\b\u0097\u0001\u0010NR+\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0099\u0001\u00101\"\u0005\b\u009a\u0001\u0010\u0005R\u001b\u0010\u009f\u0001\u001a\t\u0012\u0004\u0012\u00020\u00130\u009c\u00018F¢\u0006\b\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001R+\u0010¢\u0001\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b \u0001\u00101\"\u0005\b¡\u0001\u0010\u0005R+\u0010¥\u0001\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b£\u0001\u00101\"\u0005\b¤\u0001\u0010\u0005R,\u0010©\u0001\u001a\u0004\u0018\u00010\u00022\t\u0010¦\u0001\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b§\u0001\u00101\"\u0005\b¨\u0001\u0010\u0005R*\u0010¯\u0001\u001a\u00020\u00102\u0007\u0010ª\u0001\u001a\u00020\u00108F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010®\u0001R,\u0010¶\u0001\u001a\u00030°\u00012\b\u0010±\u0001\u001a\u00030°\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b²\u0001\u0010³\u0001\"\u0006\b´\u0001\u0010µ\u0001R(\u0010º\u0001\u001a\u00020\u00132\u0007\u0010·\u0001\u001a\u00020\u00138F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b¸\u0001\u0010N\"\u0005\b¹\u0001\u0010\u001cR(\u0010¾\u0001\u001a\u00020\r2\u0007\u0010»\u0001\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b¼\u0001\u0010,\"\u0005\b½\u0001\u00106R0\u0010À\u0001\u001a\u0005\u0018\u00010¿\u00012\n\u0010À\u0001\u001a\u0005\u0018\u00010¿\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\bÁ\u0001\u0010Â\u0001\"\u0006\bÃ\u0001\u0010Ä\u0001R'\u0010Ç\u0001\u001a\u00020\u00132\u0006\u0010d\u001a\u00020\u00138F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bÅ\u0001\u0010N\"\u0005\bÆ\u0001\u0010\u001cR,\u0010Ë\u0001\u001a\u0004\u0018\u00010\u00022\t\u0010È\u0001\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bÉ\u0001\u00101\"\u0005\bÊ\u0001\u0010\u0005R'\u0010Î\u0001\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00138F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bÌ\u0001\u0010N\"\u0005\bÍ\u0001\u0010\u001cR'\u0010Ñ\u0001\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00138F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bÏ\u0001\u0010N\"\u0005\bÐ\u0001\u0010\u001cR'\u0010Ô\u0001\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00138F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bÒ\u0001\u0010N\"\u0005\bÓ\u0001\u0010\u001cR'\u0010×\u0001\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bÕ\u0001\u0010,\"\u0005\bÖ\u0001\u00106R)\u0010Ú\u0001\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00108F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\bØ\u0001\u0010¬\u0001\"\u0006\bÙ\u0001\u0010®\u0001R'\u0010Ý\u0001\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bÛ\u0001\u00101\"\u0005\bÜ\u0001\u0010\u0005R'\u0010à\u0001\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bÞ\u0001\u00101\"\u0005\bß\u0001\u0010\u0005R'\u0010ã\u0001\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00138F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bá\u0001\u0010N\"\u0005\bâ\u0001\u0010\u001cR&\u0010å\u0001\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00138F@FX\u0086\u000e¢\u0006\r\u001a\u0004\b\u0003\u0010N\"\u0005\bä\u0001\u0010\u001cR'\u0010è\u0001\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bæ\u0001\u00101\"\u0005\bç\u0001\u0010\u0005R'\u0010ë\u0001\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00138F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bé\u0001\u0010N\"\u0005\bê\u0001\u0010\u001cR'\u0010î\u0001\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00138F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bì\u0001\u0010N\"\u0005\bí\u0001\u0010\u001cR)\u0010ñ\u0001\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00108F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\bï\u0001\u0010¬\u0001\"\u0006\bð\u0001\u0010®\u0001R+\u0010ô\u0001\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bò\u0001\u00101\"\u0005\bó\u0001\u0010\u0005R'\u0010÷\u0001\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00138F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bõ\u0001\u0010N\"\u0005\bö\u0001\u0010\u001cR'\u0010ú\u0001\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00138F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bø\u0001\u0010N\"\u0005\bù\u0001\u0010\u001cR'\u0010ý\u0001\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00138F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bû\u0001\u0010N\"\u0005\bü\u0001\u0010\u001cR'\u0010\u0080\u0002\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bþ\u0001\u0010,\"\u0005\bÿ\u0001\u00106¨\u0006\u0081\u0002"}, d2 = {"Lhp/q1;", "", "", "v", "<init>", "(Ljava/lang/String;)V", "key", "value", "", "o0", "(Ljava/lang/String;Ljava/lang/Object;)V", "p0", "(Ljava/lang/String;Ljava/lang/String;)V", "", "q0", "(Ljava/lang/String;Z)V", "", "m0", "(Ljava/lang/String;I)V", "", "n0", "(Ljava/lang/String;J)V", "Lcom/kakao/talk/plusfriend/model/PlusFriendBotKeyboard;", "keyboard", "m1", "(Lcom/kakao/talk/plusfriend/model/PlusFriendBotKeyboard;)V", "visitTime", "n1", "(J)V", "chatLogId", "o1", "t0", "()V", "s0", "callId", "k0", "(J)Z", "v0", "u0", "V", "a", "E1", "r0", "U", "()Z", "Lorg/json/JSONObject;", "Lorg/json/JSONObject;", "jv", "l", "()Ljava/lang/String;", "jSONString", "enable", "f0", "r1", "(Z)V", "isShowEntranceFeed", "e0", "q1", "isSeeTogetherTv", "url", "E", "h1", "openLinkSettingSeeTogetherTvUrl", "g0", "s1", "isShowUnreadCount", "d0", "d1", "isOpenLinkHome", "W", "E0", "isEnablePushAlert", "friendly", "a0", "J0", "isFriendly", "token", "R", "()J", "A1", "originType", "F", "i1", "lostChatLogExist", "b0", "Y0", "isLostChatLogExist", "H", "k1", "pCT", "Ljp/c;", "deactivationType", "h", "()Ljp/c;", "C0", "(Ljp/c;)V", "userId", "M", "p1", "secretChatMemberIdBackup", "id", "y", "Z0", "migrationCurrentChatId", "lastSChatToken", "c", "x0", "confirmRequiredSchatToken", "d", "y0", "confirmedSchatToken", "A", "c1", "openLinkBackupChatMemberId", "flag", "g", "B0", "deactivateChatRoomFlag", "X", "G0", "isEntranceFeedShowingEnabled", "c0", "a1", "isNotiReadEnabled", "Z", "I0", "isFirstEntry", "N", "t1", "showWarningDialogIfOpenLink", "h0", "u1", "isShowWarningNotice", "S", "B1", "updateFeedLogId", "P", "w1", "showWarningNoticeForLinkChatLog", "O", "v1", "showWarningNoticeForFileChatLog", "j0", "z1", "isTimeChatNoiseFeedCleaned", "l0", "D1", "isWarehouseInvitedBannerClosed", "J", "()Lcom/kakao/talk/plusfriend/model/PlusFriendBotKeyboard;", "plusFriendBotKeyboard", "K", "plusFriendHomeVisitTimeByRedDot", "o", "N0", "lastLinkChatRoomTitle", "", "L", "()Ljava/util/List;", "reInvitedChatLogIds", "C", "f1", "openLinkParams", "D", "g1", "openLinkReferer", "joinTicket", "B", "e1", "openLinkJoinTicket", "currentEncType", "j", "()I", "F0", "(I)V", "enc", "LOp/a;", "chatRefererType", "m", "()LOp/a;", "L0", "(LOp/a;)V", "lastChatLogRefererType", "logId", "G", "j1", "overwriteMigrationLogIdFrom", "shown", "i0", "x1", "isShownSpamAlert", "Lcom/kakao/talk/chatroom/ChatLastMessageAttachment;", "lastMessageAttachment", "p", "()Lcom/kakao/talk/chatroom/ChatLastMessageAttachment;", "O0", "(Lcom/kakao/talk/chatroom/ChatLastMessageAttachment;)V", "n", "M0", "lastCheckedUnreadMentionLogId", "ids", "i", "D0", "displayUserIds", "x", "X0", "logMetaRevision", "Q", "y1", "syncedLogMetaRevision", "k", "K0", "inviterId", "I", "l1", "partnerChatSpamReportViewExpanded", "b", "w0", "autoDeletePeriod", "w", "W0", "linkifyId", "q", "P0", "latestLinkifyId", "t", "T0", "linkifyEffectClickTime", "V0", "linkifyGiftClickTime", "getLinkifyBannerId", "R0", "linkifyBannerId", "s", "S0", "linkifyBannerShowTime", "r", "Q0", "linkifyBannerCloseTime", "u", "U0", "linkifyEffectCount", "z", "b1", "openChatMarketWelcomeMessages", "T", "C1", "userDeletedAllLogIdForCommunity", "e", "z0", "createdAt", "f", "A0", "creatorUserId", "Y", "H0", "isExcludedFromAppBadge", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2723q1 {
    public static final int c = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public JSONObject jv;

    public C2723q1(String str) {
        JSONObject jSONObject;
        if (str == null || str.length() == 0) {
            jSONObject = new JSONObject();
        } else {
            try {
                jSONObject = new JSONObject(str);
            } catch (JSONException unused) {
                jSONObject = new JSONObject();
            }
        }
        this.jv = jSONObject;
    }

    public final long A() {
        return this.jv.optLong("openLinkChatMemberIdBackup", 0L);
    }

    public final void A0(long j) {
        n0("creatorUserId", j);
    }

    public final void A1(long j) {
        n0("token", j);
    }

    public final String B() {
        return this.jv.optString("openlinkJoinTicket", null);
    }

    public final void B0(boolean z) {
        q0("deactivateChatRoom", z);
    }

    public final void B1(long j) {
        n0("updateFeedLogId", j);
    }

    public final String C() {
        return this.jv.optString("params", null);
    }

    public final void C0(EnumC2845c enumC2845c) {
        Intrinsics.j(enumC2845c, "deactivationType");
        m0("insecureChatRoomType", enumC2845c.getValue());
    }

    public final void C1(long j) {
        n0("userDeletedAllLogIdForCommunity", j);
    }

    public final String D() {
        return this.jv.optString("openlinkReferer", null);
    }

    public final void D0(String str) {
        p0("display_user_ids", str);
    }

    public final void D1(boolean z) {
        q0("is_warehouse_invited_banner_closed", z);
    }

    public final String E() {
        String strOptString = this.jv.optString("openLinkSettingSeeTogetherTvUrl", "");
        Intrinsics.i(strOptString, "optString(...)");
        return strOptString;
    }

    public final void E0(boolean z) {
        q0("pushAlert", z);
    }

    public final void E1() {
        this.jv.remove("cecall_notice_folded_call_id");
    }

    public final String F() {
        return this.jv.optString("origin", null);
    }

    public final void F0(int i) {
        m0("enc", i);
    }

    public final long G() {
        return this.jv.optLong("overwriteMigrationLogIdFrom", -1L);
    }

    public final void G0(boolean z) {
        q0("ef", z);
    }

    public final String H() {
        return this.jv.optString("pct", null);
    }

    public final void H0(boolean z) {
        q0("excludedFromAppBadge", z);
    }

    public final boolean I() {
        return this.jv.optBoolean("partnerChatSpamReportViewExpanded", true);
    }

    public final void I0(boolean z) {
        q0("first_entry", z);
    }

    public final PlusFriendBotKeyboard J() {
        Object objOpt = this.jv.opt("plusFriendBotKeyboard");
        JSONObject jSONObject = objOpt instanceof JSONObject ? (JSONObject) objOpt : null;
        if (jSONObject != null) {
            return PlusFriendBotKeyboard.Companion.fromJson(jSONObject);
        }
        return null;
    }

    public final void J0(boolean z) {
        q0("friendly", z);
    }

    public final long K() {
        return this.jv.optLong("plusFriendHomeVisitTimeByRedDot");
    }

    public final void K0(long j) {
        n0("inviterId", j);
    }

    public final List<Long> L() {
        String strOptString = this.jv.optString("reinvitedChatLogIds", null);
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.addAll(a.f(new JSONArray(strOptString)));
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public final void L0(Op.a aVar) {
        Intrinsics.j(aVar, "chatRefererType");
        m0("chat_referer_type", aVar.getValue());
    }

    public final long M() {
        return this.jv.optLong("secretChatMemberIdBackup", 0L);
    }

    public final void M0(long j) {
        n0("last_checked_unread_mention", j);
    }

    public final boolean N() {
        return this.jv.optBoolean("showWarningDialogIfOpenChat", true);
    }

    public final void N0(String str) {
        p0("lastOpenlinkChatRoomTitle", str);
    }

    public final boolean O() {
        return this.jv.optBoolean("warningNoticeForFileChatLog", true);
    }

    public final void O0(ChatLastMessageAttachment chatLastMessageAttachment) {
        C2675e c2675e = C2675e.a;
        Intrinsics.g(chatLastMessageAttachment);
        p0("last_message_attachment", c2675e.d(chatLastMessageAttachment));
    }

    public final boolean P() {
        return this.jv.optBoolean("warningNoticeForLinkChatLog", true);
    }

    public final void P0(String str) {
        Intrinsics.j(str, "value");
        p0("latestLinkifyId", str);
    }

    public final long Q() {
        return this.jv.optLong("log_meta_synced_revision", 0L);
    }

    public final void Q0(long j) {
        n0("linkifyBannerCloseTime", j);
    }

    public final long R() {
        return this.jv.optLong("token", 0L);
    }

    public final void R0(String str) {
        Intrinsics.j(str, "value");
        p0("linkifyBannerId", str);
    }

    public final long S() {
        return this.jv.optLong("updateFeedLogId", 0L);
    }

    public final void S0(long j) {
        n0("linkifyBannerShowTime", j);
    }

    public final long T() {
        return this.jv.optLong("userDeletedAllLogIdForCommunity", 0L);
    }

    public final void T0(long j) {
        n0("linkifyEffectClickTime", j);
    }

    public final boolean U() {
        return this.jv.has("excludedFromAppBadge");
    }

    public final void U0(int i) {
        m0("linkifyEffectCount", i);
    }

    public final boolean V(long callId) {
        return this.jv.optLong("cecall_notice_folded_call_id", 0L) == callId;
    }

    public final void V0(long j) {
        n0("linkifyGiftClickTime", j);
    }

    public final boolean W() {
        return this.jv.optBoolean("pushAlert", true);
    }

    public final void W0(String str) {
        Intrinsics.j(str, "value");
        p0("linkifyId", str);
    }

    public final boolean X() {
        return this.jv.optBoolean("ef", true);
    }

    public final void X0(long j) {
        n0("log_meta_revision", j);
    }

    public final boolean Y() {
        return this.jv.optBoolean("excludedFromAppBadge", false);
    }

    public final void Y0(boolean z) {
        q0("isLostChatLogExist", z);
    }

    public final boolean Z() {
        return this.jv.optBoolean("first_entry", true);
    }

    public final void Z0(long j) {
        n0("link_url", j);
    }

    public final void a(long callId) {
        n0("cecall_notice_folded_call_id", callId);
    }

    public final boolean a0() {
        return this.jv.optBoolean("friendly", false);
    }

    public final void a1(boolean z) {
        q0("notiRead", z);
    }

    public final int b() {
        return this.jv.optInt("autoDeletePeriod", 0);
    }

    public final boolean b0() {
        return this.jv.optBoolean("isLostChatLogExist", false);
    }

    public final void b1(String str) {
        p0("openChatMarketWelcomeMessages", str);
    }

    public final long c() {
        return this.jv.optLong("confirmRequiredSchatToken", 0L);
    }

    public final boolean c0() {
        return this.jv.optBoolean("notiRead", true);
    }

    public final void c1(long j) {
        n0("openLinkChatMemberIdBackup", j);
    }

    public final long d() {
        return this.jv.optLong("confirmedSchatToken", 0L);
    }

    public final boolean d0() {
        return this.jv.optBoolean("openlinkHome", false);
    }

    public final void d1(boolean z) {
        q0("openlinkHome", z);
    }

    public final long e() {
        return this.jv.optLong("createdAt", 0L);
    }

    public final boolean e0() {
        return this.jv.optBoolean("openLinkSettingSeeTogetherTv", true);
    }

    public final void e1(String str) {
        p0("openlinkJoinTicket", str);
    }

    public final long f() {
        return this.jv.optLong("creatorUserId", 0L);
    }

    public final boolean f0() {
        return this.jv.optBoolean("openlinkSettingShowInOutFeed", true);
    }

    public final void f1(String str) {
        p0("params", str);
    }

    public final boolean g() {
        return this.jv.optBoolean("deactivateChatRoom", false);
    }

    public final boolean g0() {
        return this.jv.optBoolean("openlinkSettingShowUnreadCount", true);
    }

    public final void g1(String str) {
        p0("openlinkReferer", str);
    }

    public final EnumC2845c h() {
        return EnumC2845c.INSTANCE.a(this.jv.optInt("insecureChatRoomType", -1));
    }

    public final boolean h0() {
        return this.jv.optBoolean("warningNotice", false);
    }

    public final void h1(String str) {
        Intrinsics.j(str, "url");
        p0("openLinkSettingSeeTogetherTvUrl", str);
    }

    public final String i() {
        return this.jv.optString("display_user_ids", "");
    }

    public final boolean i0() {
        return this.jv.optBoolean("shown_spam_alert", false);
    }

    public final void i1(String str) {
        p0("origin", str);
    }

    public final int j() {
        return this.jv.optInt("enc", -1);
    }

    public final boolean j0() {
        return this.jv.optBoolean("isTimeChatNoiseFeedCleaned", false);
    }

    public final void j1(long j) {
        n0("overwriteMigrationLogIdFrom", j);
    }

    public final long k() {
        return this.jv.optLong("inviterId", 0L);
    }

    public final boolean k0(long callId) {
        return this.jv.optLong("voice_room_notice_unfold", 0L) == callId;
    }

    public final void k1(String str) {
        p0("pct", str);
    }

    public final synchronized String l() {
        String string;
        string = this.jv.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    public final boolean l0() {
        return this.jv.optBoolean("is_warehouse_invited_banner_closed", false);
    }

    public final void l1(boolean z) {
        q0("partnerChatSpamReportViewExpanded", z);
    }

    public final Op.a m() {
        return Op.a.INSTANCE.a(this.jv.optInt("chat_referer_type", 0));
    }

    public final synchronized void m0(String key, int value) {
        Intrinsics.j(key, "key");
        try {
            this.jv.put(key, value);
        } catch (JSONException unused) {
        }
    }

    public final void m1(PlusFriendBotKeyboard keyboard) throws JSONException {
        Intrinsics.j(keyboard, "keyboard");
        o0("plusFriendBotKeyboard", keyboard.createJSONObject());
    }

    public final long n() {
        return this.jv.optLong("last_checked_unread_mention", 0L);
    }

    public final synchronized void n0(String key, long value) {
        Intrinsics.j(key, "key");
        try {
            this.jv.put(key, value);
        } catch (JSONException unused) {
        }
    }

    public final void n1(long visitTime) throws JSONException {
        n0("plusFriendHomeVisitTimeByRedDot", visitTime);
    }

    public final String o() {
        return this.jv.optString("lastOpenlinkChatRoomTitle", null);
    }

    public final synchronized void o0(String key, Object value) {
        Intrinsics.j(key, "key");
        try {
            this.jv.put(key, value);
        } catch (JSONException unused) {
        }
    }

    public final void o1(long chatLogId) {
        List<Long> listL = L();
        if (listL.contains(Long.valueOf(chatLogId))) {
            return;
        }
        listL.add(Long.valueOf(chatLogId));
        p0("reinvitedChatLogIds", new JSONArray((Collection) listL).toString());
    }

    public final ChatLastMessageAttachment p() {
        try {
            if (!this.jv.has("last_message_attachment")) {
                return null;
            }
            C2675e c2675e = C2675e.a;
            String string = this.jv.getString("last_message_attachment");
            Intrinsics.i(string, "getString(...)");
            return c2675e.c(string);
        } catch (Exception unused) {
            return null;
        }
    }

    public final synchronized void p0(String key, String value) {
        Intrinsics.j(key, "key");
        try {
            this.jv.put(key, value);
        } catch (JSONException unused) {
        }
    }

    public final void p1(long j) {
        n0("secretChatMemberIdBackup", j);
    }

    public final String q() {
        String strOptString = this.jv.optString("latestLinkifyId", "");
        Intrinsics.i(strOptString, "optString(...)");
        return strOptString;
    }

    public final synchronized void q0(String key, boolean value) {
        Intrinsics.j(key, "key");
        try {
            this.jv.put(key, value);
        } catch (JSONException unused) {
        }
    }

    public final void q1(boolean z) {
        q0("openLinkSettingSeeTogetherTv", z);
    }

    public final long r() {
        return this.jv.optLong("linkifyBannerCloseTime", 0L);
    }

    public final void r0() {
        this.jv.remove("last_message_attachment");
    }

    public final void r1(boolean z) {
        q0("openlinkSettingShowInOutFeed", z);
    }

    public final long s() {
        return this.jv.optLong("linkifyBannerShowTime", 0L);
    }

    public final synchronized void s0() {
        this.jv.remove("openlinkJoinTicket");
    }

    public final void s1(boolean z) {
        q0("openlinkSettingShowUnreadCount", z);
    }

    public final long t() {
        return this.jv.optLong("linkifyEffectClickTime", 0L);
    }

    public final synchronized void t0() {
        this.jv.remove("openlinkReferer");
    }

    public final void t1(boolean z) {
        q0("showWarningDialogIfOpenChat", z);
    }

    public final int u() {
        return this.jv.optInt("linkifyEffectCount", 0);
    }

    public final void u0() {
        this.jv.remove("voice_room_notice_unfold");
    }

    public final void u1(boolean z) {
        q0("warningNotice", z);
    }

    public final long v() {
        return this.jv.optLong("linkifyGiftClickTime", 0L);
    }

    public final void v0(long callId) {
        n0("voice_room_notice_unfold", callId);
    }

    public final void v1(boolean z) {
        q0("warningNoticeForFileChatLog", z);
    }

    public final String w() {
        String strOptString = this.jv.optString("linkifyId", "");
        Intrinsics.i(strOptString, "optString(...)");
        return strOptString;
    }

    public final void w0(int i) {
        m0("autoDeletePeriod", i);
    }

    public final void w1(boolean z) {
        q0("warningNoticeForLinkChatLog", z);
    }

    public final long x() {
        return this.jv.optLong("log_meta_revision", 0L);
    }

    public final void x0(long j) {
        n0("confirmRequiredSchatToken", j);
    }

    public final void x1(boolean z) {
        q0("shown_spam_alert", z);
    }

    public final long y() {
        return this.jv.optLong("link_url", 0L);
    }

    public final void y0(long j) {
        n0("confirmedSchatToken", j);
    }

    public final void y1(long j) {
        n0("log_meta_synced_revision", j);
    }

    public final String z() {
        return this.jv.optString("openChatMarketWelcomeMessages", "");
    }

    public final void z0(long j) {
        n0("createdAt", j);
    }

    public final void z1(boolean z) {
        q0("isTimeChatNoiseFeedCleaned", z);
    }
}
