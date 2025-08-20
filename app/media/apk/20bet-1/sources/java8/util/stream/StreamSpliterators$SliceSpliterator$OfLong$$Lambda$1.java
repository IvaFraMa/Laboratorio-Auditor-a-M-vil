package java8.util.stream;

import java8.util.function.LongConsumer;
import java8.util.stream.StreamSpliterators;
/* loaded from: classes6.dex */
public final /* synthetic */ class StreamSpliterators$SliceSpliterator$OfLong$$Lambda$1 implements LongConsumer {
    private static final StreamSpliterators$SliceSpliterator$OfLong$$Lambda$1 instance = new StreamSpliterators$SliceSpliterator$OfLong$$Lambda$1();

    private StreamSpliterators$SliceSpliterator$OfLong$$Lambda$1() {
    }

    public static LongConsumer lambdaFactory$() {
        return instance;
    }

    @Override // java8.util.function.LongConsumer
    public void accept(long j) {
        StreamSpliterators.SliceSpliterator.OfLong.lambda$emptyConsumer$151(j);
    }
}
