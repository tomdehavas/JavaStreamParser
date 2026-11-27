package com.nexusalpha.utility.io.stream;

import java.io.*;

/**
 * For parsing input streams and feeding the results into output streams, arrays or strings.
 *
 * <b>Author:</b> Tom de Havas
 * <br><b>Approval:</b> Chris Best or Ryan Baldwin
 * <br><b>Circulation:</b> NAL Only
 * <p>
 * <h2>General Information</h2>
 *
 * <h3>Recent Changes</h3>
 *
 * The addition of readPositionStore() and readPositionRestore() methods allow for re-parsing a stream.
 * <p>
 * The addition of the 'compareAbbreveatedNextByteSequence' provides significant support for situations where
 * byte sequences in an incoming stream can be abbreviated such as an enquiry from and SMS phone. E.g. Roch instead
 * of rochester.
 * <p>
 * Case insensitivity has now been added. This is off by default but can be switched on and off via two methods. It
 * effects all methods that compare bytes.
 * <p>
 * getLengthOfRead provides an indication of the number of bytes read so far.
 * <p>
 * The "match" methods have been depreciated to be replaced by the "compareNext" methods which do the same job but
 * are a little more flexable. They return -1 when no match is found. The "match" methods used to throw an
 * InputStreamParserException. This is now reserved for buffer overflows only.
 * <p>
 * You can now determine the buffer size in the constructor. It used to be 1024 by default. Pass in 10 to get a
 * buffer of 1024.
 * <p>
 * There were a couple of methods that broke the naming conventions, these have been renamed.
 * <p>
 * There are methods to detect an end of stream before it happens, these should now be used rather than allowing
 * an EOFException to be thrown.
 * When match methods
 * <p>
 *
 * <h3>Description</h3>
 * If you have an input stream and need to process the bytes coming in then this class provides the support you need.
 * This class is ideal for extracting data from an input stream. The extracted data can be provided in byte arrays or
 * or fed to any output stream or provided as strings.
 * It can be used simply to extract bytes between two given delemiters, read simple
 * record formats or it can serve to interpret far more complex syntaxes.
 * Often you will be looking for a certain byte sequence or byte or reading to some other
 * byte sequence or byte. Perhaps looking for one of a number of possible byte sequences.
 * Bytes or byte sequences can be passed in as chars or strings making it very simple.
 * This class provides you with an
 * easy to use and very comprehensive set of methods that allow you to intelligently handle an incoming stream.
 * You can use this class to extract data from almost any format you care to mention.
 * <p>
 * Look at InputStreamParserTests.java to see examples of the use of this class.
 * <p>
 * No provision is made in this class for going backwards on a stream, there is no 'seek' or push back operation as
 * yet but it is intended to add such facilities at a later date.
 * <p>
 * <h3>Features</h3>
 * <li>Highly orthogonal method set.
 * </li><li>Methods optimised for both complex and simple cases.
 * </li>
 * <br><h3>Typical Applications</h3>
 * <li>Extracting data from a communication stream or redirecting it
 * </li><li>Extracting string between given delemiters e.g. [connect 2400]
 * </li><li>Extracting a value for a given field e.g. [User]="Jimbo Bimbo"
 * </li><li>Recieving data from radio transmissions where a stream of data might be interupted
 * </li><li>Redirecting streams to appropriate handlers based on content
 * </li><li>Simple extraction of data send between given bytes or byte sequences
 * </li><li>Directing action to be taken based on recieved byte sequences
 * </li><li>Simple reading of comma seperated variable files
 * </li><li>Reading most formats of file or data stream
 * </li>
 * <br><h2>Functionality</h2>
 * <listing>
 * parse.ignoreUntilByte()
 * parse.ignoreUntilByteSequence()
 * parse.ignoreWhileByte()
 * parse.ignoreWhileNotByte()
 * parse.compareNextByte()
 * parse.compareNextByteSequence()
 * parse.compareAbbreviatedNextByteSequence()
 * parse.takeUntilByte()
 * parse.takeUntilByteSequence()
 * parse.takeUntilEndOfStream()
 * parse.takeWhileByte()
 * parse.takeWhileNotByte()
 * parse.takeLength()
 * parse.ignoreLength()
 * parse.stringUntilByte()
 * parse.stringUntilByteSequence()
 * parse.stringWhileByte()
 * parse.stringWhileNotByte()
 * parse.stringLength()
 * parse.readByte()
 * </listing>
 * <p>
 * Primary methods can be divided into 'Take', 'Ignore' and 'Compare' methods.
 * All the 'take' methods are mirrored by 'string' methods that do the same thing but rather then putting the
 * results into an array or a stream. The results are returned as a string.
 * <p>
 * <li>'Take' methods, take bytes while or until a contition is met, putting them into the given array or stream.
 * </li><li>'String' methods, take bytes while or until a contition is met, returning them as a string.
 * </li><li>'Ignore' methods, ignore/skip bytes while or until a condition is met.
 * </li><li>'Compare' methods, skip bytes provided they match one of a number of given byte sequences or byte sets.
 * </li>
 * <p>
 * The conditions to be met are typically those below but readers should look at the comments for each method
 * to fully appreciate what that method can do.
 * <p>
 * Byte sequences or single bytes can be passed in as strings and chars if
 * prefered, in all the conditions below. It is often more useful that way.
 * <p>
 * <li>'UntilByteSequence' will read or ignore bytes until (up to) one of a number of given byte sequences. The
 * recognised byte sequence is discarded.
 * </li><li>'UntilByte' will read or ignore bytes until (up to) one of a number of given byte values.
 * </li><li>'UntilEndOfStream' will read bytes until end of file. There is no ignoreUntilEndOfStream
 * </li><li>'WhileByte' will read or ignore bytes while they are one of a number of given byte values.
 * </li><li>'WhileNotByte' will read or ignore bytes while they are NOT one of a number of given byte values.
 * </li><li>'Length' will read or ignore some length of bytes
 * </li>
 * <p>
 * NOTE: Where a number of possible bytes or byte sequences are passed into a method in an array for matching or as
 * part of the 'Until' condition then the index of the one used is returned. The index returned can be used in the
 * original array to find the byte or byte sequence or can be used in a switch statement. -1 is returned if no match
 * was found.
 * <p>
 * NOTE: All 'Until' methods dispose of the byte or sequence when they find it e.g. takeUntilByte will return having
 * thrown away the byte it was able to match.
 * <h3>Protocol</h3>
 * Once the constructor has been called and a input stream reference passed in then any other method may be called
 * at any point. The constructor also takes a parameter powerOfTwoBufferSize this will allow the parser to have a
 * buffer of size 2 to the power of the number passed in. Thus if you pass in 8 you will get a buffer of 256. You
 * should not do anything that would return a string larger then 255 characters on any string method. Also you must not
 * look for any byte sequence longer than 255 characters or the buffer will overflow. If you need a bigger buffer,
 * pass in a bigger number!
 *
 * Three exceptions can be thrown.
 *
 * InputStreamParserException - This is thrown when there is an irrecoverable error
 * in the operation of the Input Stream Parser. Usually a buffer overflow.
 *
 * EOFException - This is thrown by this class when an end of stream is reached unexpectedly normally
 * the compareNextEndOfStream methode can be used to avoid this.
 *
 * IOException - is passed straight through.
 *
 * There is currently no provision for any kind of time out. The user must therfore time out on their own
 * thread if they are concerned about this.
 *
 * <p>
 * <br><h2>Reliability</h2>
 * <br><h3>Testing</h3>
 * See the test class.
 * <br><h3>Internal Failure Effects</h3>
 * There are no known internal falures.
 * <br><h3>External Failure Immunity</h3>
 * Supplying incorrect parameter values will usually lead to an exception sooner or later.
 * Direct accessing the stream passed into InputStreamParser WILL cause problems. InputStreamParser has its own
 * internal buffer so you will lose characters by bypassing it. Also EndOfStream on the stream is not necessarily
 * the same as EndOfStream on the InputStreamParser. This is of corse to the buffering of characters.
 * <p>
 * <li>where an array is passed in, in a take method, if it does not contain sufficient space an exception will be
 * thrown.
 * </li><li>where an sequence was not found or matched an exception will be thrown.
 * </li>
 * <p>
 * <br><h2>Application</h2>
 * <br><h3>Warnings</h3>
 * If you mess with the input stream outside of this object it may cause problems, as the object may buffer bytes read
 * from the stream, from time to time. These bytes will be read in when the next method is called and will disrupt
 * the stream.
 * <p>
 * If you are expecting one of say 6000 possible byte sequences held in a database, it would not be a good idea to
 * create an array of these and pass them into one of this classes methods.
 * Although it could be done, ask yourself whether you could not, with the addition of a delemiter, read the
 * sequence until the delemiter and then allow the database to do the comparison work.
 * <p>
 * Be aware that the 'UntilByteSequence' and 'UntilByte' will throw away the terminating sequence or terminating
 * byte when they find it.
 * If you want to do 'UntilByte' but preserve the terminating byte in the stream then use a 'WhileNot' method instead.
 * When a 'WhileNot' method finds a terminating byte it leaves it in the stream.
 * <p>
 * When using this on top of an InputStream you may need to provide some sort of timeout or it can wait forever.
 * <p>
 * If you have a couple of sequences you are looking for then the methods will always look through trying to
 * match the sequences provided in the order they were provided. e.g. 'CATERPILLAR' 'CAT' will return which ever is
 * first in the UntilByteSequence array when the word 'CATERPILLER' is in the stream.
 * <p>
 * <br><h3>Efficiency</h3>
 * Currently this class has not been optimised for efficiency. Where you pass in a single terminating sequence it
 * simply puts it into the first eliment of an array of terminating sequences and calls the method that handles
 * multiple terminating sequences. This is not a huge overhead and will be improved in the future.
 *
 * <br><h2>Application Examples</h2>
 * <br><h3>Reading CSV, HTTP and XML files</h3>
 * An example of XML, HTTP and CSV parsing is given in 'InputStreamParserTests.java' There is also a file of test
 * data for it to read.
 *
 *
 */


public class InputStreamParser
	{

	/**
	 * Constructor
	 *
	 * @param stream - the input stream to be read from. You should not access this stream directly at any time
	 * as the InputStreamParser has its own buffering which you would short cut, thus loosing characters.
	 *
	 * @param powerOfTwoBufferSize Sets the buffer in the InputStreamParser to be two to the power of the value
	 * passed in. e.g. 8 gives a buffer size of 256, 10 gives 1024 etc. 1024 is normally plenty. You can use up to the
	 * buffer size minus one. You can overflow the buffer by using a 'string' method of this class to return a string
	 * that is bigger then the buffer size minus one. And you can overflow the buffer by passing in a byte seqence
	 * that is bigger then the buffer size minus one. Doing either will throw an InputStreamParserException.
	 * <listing>1<<powerOfTwoBufferSize-1 </listing> bytes where powerOfTwoBufferSize is a number given to the
	 *
	 *
	 */


	public InputStreamParser(InputStream stream, int powerOfTwoBufferSize)
		{
		mInputStream = stream;
		mBufferSize = 1 << powerOfTwoBufferSize;
		mBufferMask = mBufferSize - 1;
		mInputBuffer = new byte[mBufferSize];
		mIndexInOfInputBuffer = 0;                         //Index for above buffer
		mIndexOutOfInputBuffer = 0;                        //Index for above buffer
		mBufferIndexStack = new int[256];               //Used by readPosition*() methods
		mBufferIndexStackPointer = 0;                   //Used by the BufferIndexStack
		mLengthOfTake = 0;
		mLengthOfRead = 0;
		mCase = 0;
		mCompareFlags = 0;
		}


	/**
	 * Where one of the 'take' methods of this class has been called, this method will return the number of bytes
	 * that were taken.
	 *
	 * @return number of bytes taken in last 'take' method call
	 *
	 */


	public int getTakenLength()
		{
		return mLengthOfTake;
		}


	/**
	 * This method will return the number of bytes
	 * that have been read.
	 *
	 * @return number of bytes taken in last 'take' method call
	 *
	 */


	public int getReadLength()
		{
		return mLengthOfRead;
		}


	/**
	 * Where 'match' or 'until' methods were called. This method gives the index of the found byte or byte sequence
	 * in the array that was passed in.
	 *
	 * @return Index in the array of the byte or byte sequence that lead the last method to terminate.
	 * This can be used to drive a switch statement. Indexes start at 0. -1 is returned if no terminating byte
	 * sequence was found.
	 *
	 */


	public int getWhichByteOrSequence()
		{
		return mCase;
		}


	/**
	 * All methods called after a call to this method are case insensitive
	 *
	 */


	public void setCaseInsensitive()
		{
		mCompareFlags |= 0x01;
		}


	/**
	 * All methods called after a call to this method are case sensitive which is the default
	 *
	 */


	public void setCaseSensitive()
		{
		mCompareFlags &= 0xFE;
		}


	/**
	 * Takes bytes from a stream until a certain byte sequence is found. Looks for a single byte sequence or
	 * one of a number of possible byte sequences as termination markers. Throw away the found termination marker.
	 * The 'stringUntil' method family is identical to the 'takeUntil' family but returns a string as opposed
	 * to the number of characters read in.
	 *
	 * @param untilByteSequence if untilByteSequence is an array of arrays then each sub-array inputs one of the
	 * possible terminating byte sequences.
	 * if untilByteSequence is an array then it inputs the single terminating byte sequence.
	 * if untilByteSequence is an array of strings then each string inputs one of the
	 * possible terminating byte sequences.
	 * if untilByteSequence is an array then it inputs the single terminating byte sequence.
	 *
	 * @return the string taken. (Note: Lenght limitation! See 'InputStreamParserException')
	 *
	 * Where a number of terminating sequences were passed in, a call to getWhichByteOrSequence() returns the index in the array
	 * of the one that lead to the termination. This can be used to drive a switch statement. Indexes start at 0.
	 * -1 is returned if no terminating byte sequence was found.
	 *
	 * A call to getTakenLength() will return the number of characters taken.
	 *
	 * @exception IOException is passed through.
	 *
	 * @exception EOFException is thrown if an unexpected end of stream is reached. Use compareNextEndOfStream() to avoid
	 * this.
	 *
	 * @exception InputStreamParserException is thrown if a terminating byte sequence or returned string was
	 * longer than <listing>1<<powerOfTwoBufferSize-1 </listing> bytes where powerOfTwoBufferSize is a number given to the constructor.
	 *
	 */


	public String stringUntilByteSequence(String untilByteSequence) throws EOFException, IOException, InputStreamParserException
		{
		byte[] take = new byte[mBufferSize];
		int i = takeUntilByteSequence(take, untilByteSequence);
		return new String(take, 0, i);
		}


	/** See first method of this name for comments */
	public String stringUntilByteSequence(String[] untilByteSequence) throws EOFException, IOException, InputStreamParserException
		{
		byte[] take = new byte[mBufferSize];
		int i = takeUntilByteSequence(take, untilByteSequence);
		return new String(take, 0, i);
		}


	/** See first method of this name for comments */
	public String stringUntilByteSequence(byte[] untilByteSequence) throws EOFException, IOException, InputStreamParserException
		{
		byte[] take = new byte[mBufferSize];
		int i = takeUntilByteSequence(take, untilByteSequence);
		return new String(take, 0, i);
		}


	/** See first method of this name for comments */
	public String stringUntilByteSequence(byte[][] untilByteSequence) throws EOFException, IOException, InputStreamParserException
		{
		byte[] take = new byte[mBufferSize];
		int i = takeUntilByteSequence(take, untilByteSequence);
		return new String(take, 0, i);
		}


	/**
	 * Takes bytes from a stream until a certain byte sequence is found. Looks for a single byte sequence or
	 * one of a number of possible byte sequences as termination markers. Throws away the found termination marker.
	 * The bytes are passed into the array or stream.
	 *
	 * @param take A byte array or an OutputStream in which to take the bytes.
	 *
	 * @param untilByteSequence if untilByteSequence is an array of arrays then each sub-array inputs one of the
	 * possible terminating byte sequences.
	 * if untilByteSequence is an array then it inputs the single terminating byte sequence.
	 * if untilByteSequence is an array of strings then each string inputs one of the
	 * possible terminating byte sequences.
	 * if untilByteSequence is a string then it inputs the single terminating byte sequence.
	 *
	 * @return the number of taken bytes.
	 *
	 * Where a number of terminating sequences were passed in, a call to getWhichByteOrSequence() returns the index in the array
	 * of the one that lead to the termination. This can be used to drive a switch statement. Indexes start at 0.
	 *
	 *
	 * A call to getTakenLength() will return the number of characters taken.
	 *
	 * @exception IOException is passed through.
	 *
	 * @exception EOFException is thrown if an unexpected end of stream is reached. Use compareNextEndOfStream() to avoid
	 * this.
	 *
	 * @exception InputStreamParserException is thrown if a terminating byte sequence was longer than
	 * <listing>1<<powerOfTwoBufferSize-1 </listing> bytes where powerOfTwoBufferSize is a number given to the constructor.
	 *
	 */


	public int takeUntilByteSequence(byte[] take, String untilByteSequence) throws EOFException, IOException, InputStreamParserException
		{
		int i;
		mLengthOfTake = 0;
		while (compareNextByteSequence(untilByteSequence, true) < 0)
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return mLengthOfTake;
		}


	/** See first method of this name for comments */
	public int takeUntilByteSequence(byte[] take, String[] untilByteSequence) throws EOFException, IOException, InputStreamParserException
		{
		int i;
		mLengthOfTake = 0;
		while (compareNextByteSequence(untilByteSequence, true) < 0)
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return mLengthOfTake;
		}


	/** See first method of this name for comments */
	public int takeUntilByteSequence(byte[] take, byte[] untilByteSequence) throws EOFException, IOException, InputStreamParserException
		{
		int i;
		mLengthOfTake = 0;
		while (compareNextByteSequence(untilByteSequence, true) < 0)
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return mLengthOfTake;
		}


	/** See first method of this name for comments */
	public int takeUntilByteSequence(byte[] take, byte[][] untilByteSequence) throws EOFException, IOException, InputStreamParserException
		{
		int i;
		mLengthOfTake = 0;
		while (compareNextByteSequence(untilByteSequence, true) < 0)
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return mLengthOfTake;
		}


	/** See first method of this name for comments */
	public int takeUntilByteSequence(OutputStream take, String untilByteSequence) throws EOFException, IOException, InputStreamParserException
		{
		int i;
		mLengthOfTake = 0;
		while (compareNextByteSequence(untilByteSequence, true) < 0)
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return mLengthOfTake;
		}


	/** See first method of this name for comments */
	public int takeUntilByteSequence(OutputStream take, String[] untilByteSequence) throws EOFException, IOException, InputStreamParserException
		{
		int i;
		mLengthOfTake = 0;
		while (compareNextByteSequence(untilByteSequence, true) < 0)
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return mLengthOfTake;
		}


	/** See first method of this name for comments */
	public int takeUntilByteSequence(OutputStream take, byte[] untilByteSequence) throws EOFException, IOException, InputStreamParserException
		{
		int i;
		mLengthOfTake = 0;
		while (compareNextByteSequence(untilByteSequence, true) < 0)
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return mLengthOfTake;
		}


	/** See first method of this name for comments */
	public int takeUntilByteSequence(OutputStream take, byte[][] untilByteSequence) throws EOFException, IOException, InputStreamParserException
		{
		int i;
		mLengthOfTake = 0;
		while (compareNextByteSequence(untilByteSequence, true) < 0)
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return mLengthOfTake;
		}


	/**
	 * Takes bytes from a stream until a certain byte is found. Looks for a single byte or
	 * one of a number of possible bytes as termination markers. Throws away the found termination marker.
	 * The 'stringUntil' method family is identical to the 'takeUntil' family but returns a string as opposed
	 * to the number of characters read in.
	 *
	 * @param untilByte if untilByte is an array of bytes then each byte is one of the
	 * possible terminating bytes.
	 * if untilByte is a byte then it inputs the single terminating byte.
	 * if untilByteSequence is a string then each character is one of the
	 * possible terminating bytes.
	 * if untilByteSequence is a character then it inputs the single terminating byte.
	 *
	 * @return the string taken. (Note: Lenght limitation! See 'InputStreamParserException')
	 *
	 * Where a number of terminating bytes were passed in, a call to getWhichByteOrSequence() returns the index in the array
	 * of the byte that lead to the termination. This can be used to drive a switch statement. Indexes start at 0.
	 * -1 is returned if no terminating byte was found.
	 *
	 * A call to getTakenLength() will return the number of characters taken.
	 *
	 * @exception IOException is passed through.
	 *
	 * @exception EOFException is thrown if an unexpected end of stream is reached. Use compareNextEndOfStream() to avoid
	 * this.
	 *
	 * @exception InputStreamParserException is thrown if a returned string was
	 * longer than <listing>1<<powerOfTwoBufferSize-1 </listing> bytes where powerOfTwoBufferSize is a number given to
	 * the constructor.
	 *
	 */


	public String stringUntilByte(char untilByte) throws EOFException, IOException, InputStreamParserException
		{
		byte[] take = new byte[mBufferSize];
		int i = takeUntilByte(take, untilByte);
		return new String(take, 0, i);
		}


	/** See first method of this name for comments */
	public String stringUntilByte(String untilByte) throws EOFException, IOException, InputStreamParserException
		{
		byte[] take = new byte[mBufferSize];
		int i = takeUntilByte(take, untilByte);
		return new String(take, 0, i);
		}


	/** See first method of this name for comments */
	public String stringUntilByte(byte untilByte) throws EOFException, IOException, InputStreamParserException
		{
		byte[] take = new byte[mBufferSize];
		int i = takeUntilByte(take, untilByte);
		return new String(take, 0, i);
		}


	/** See first method of this name for comments */
	public String stringUntilByte(byte[] untilByte) throws EOFException, IOException, InputStreamParserException
		{
		byte[] take = new byte[mBufferSize];
		int i = takeUntilByte(take, untilByte);
		return new String(take, 0, i);
		}


	/**
	 * Takes bytes from a stream until a certain byte is found. Looks for a single byte or
	 * one of a number of possible bytes as termination markers. Throws away the found termination marker.
	 * The bytes are passed into the array or stream.
	 *
	 * @param take A byte array or an OutputStream in which to take the bytes.
	 *
	 * @param untilByte if untilByte is an array of bytes then each byte is one of the
	 * possible terminating bytes.
	 * if untilByte is a byte then it inputs the single terminating byte.
	 * if untilByteSequence is a string then each character is one of the
	 * possible terminating bytes.
	 * if untilByteSequence is a character then it inputs the single terminating byte.
	 *
	 * @return the number of taken bytes.
	 *
	 * Where a number of terminating bytes were passed in, a call to getWhichByteOrSequence() returns the index in the array
	 * of the byte that lead to the termination. This can be used to drive a switch statement. Indexes start at 0.
	 * -1 is returned if no terminating byte was found.
	 *
	 * A call to getTakenLength() will return the number of characters taken.
	 *
	 * @exception IOException is passed through.
	 *
	 * @exception EOFException is thrown if an unexpected end of stream is reached. Use compareNextEndOfStream() to avoid
	 * this.
	 *
	 * @exception InputStreamParserException although this exception is indicated as being thrown. This call will not
	 * throw it.
	 */


	public int takeUntilByte(byte[] take, char untilByte) throws EOFException, IOException, InputStreamParserException
		{
		int i;
		mLengthOfTake = 0;
		while (compareNextByte(untilByte, true) < 0)
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return mLengthOfTake;
		}


	/** See first method of this name for comments */
	public int takeUntilByte(byte[] take, String untilByte) throws EOFException, IOException, InputStreamParserException
		{
		int i;
		mLengthOfTake = 0;
		while (compareNextByte(untilByte, true) < 0)
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return mLengthOfTake;
		}


	/** See first method of this name for comments */
	public int takeUntilByte(byte[] take, byte untilByte) throws EOFException, IOException, InputStreamParserException
		{
		int i;
		mLengthOfTake = 0;
		while (compareNextByte(untilByte, true) < 0)
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return mLengthOfTake;
		}


	/** See first method of this name for comments */
	public int takeUntilByte(byte[] take, byte[] untilByte) throws EOFException, IOException, InputStreamParserException
		{
		int i;
		mLengthOfTake = 0;
		while (compareNextByte(untilByte, true) < 0)
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return mLengthOfTake;
		}


	/** See first method of this name for comments */
	public int takeUntilByte(OutputStream take, char untilByte) throws EOFException, IOException, InputStreamParserException
		{
		int i;
		mLengthOfTake = 0;
		while (compareNextByte(untilByte, true) < 0)
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return mLengthOfTake;
		}


	/** See first method of this name for comments */
	public int takeUntilByte(OutputStream take, String untilByte) throws EOFException, IOException, InputStreamParserException
		{
		int i;
		mLengthOfTake = 0;
		while (compareNextByte(untilByte, true) < 0)
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return mLengthOfTake;
		}


	/** See first method of this name for comments */
	public int takeUntilByte(OutputStream take, byte untilByte) throws EOFException, IOException, InputStreamParserException
		{
		int i;
		mLengthOfTake = 0;
		while (compareNextByte(untilByte, true) < 0)
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return mLengthOfTake;
		}


	/** See first method of this name for comments */
	public int takeUntilByte(OutputStream take, byte[] untilByte) throws EOFException, IOException, InputStreamParserException
		{
		int i;
		mLengthOfTake = 0;
		while (compareNextByte(untilByte, true) < 0)
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return mLengthOfTake;
		}


	/**
	 * Takes bytes from a stream until the end of stream is reached.
	 * The bytes are passed into the array or stream.
	 * The 'stringUntil' method family is identical to the 'takeUntil' family but returns a string as opposed
	 * to the number of characters read in.
	 *
	 * @return the string taken. (Note: Lenght limitation! See 'InputStreamParserException')
	 *
	 * A call to getTakenLength() will return the number of characters taken.
	 *
	 * @exception IOException is passed through.
	 *
	 * @exception InputStreamParserException is thrown if a returned string was
	 * longer than <listing>1<<powerOfTwoBufferSize-1 </listing> bytes where powerOfTwoBufferSize is a number given to
	 * the constructor.
	 *
	 * @exception InputStreamParserException although this exception is indicated as being thrown. This call will not
	 * throw it.
	 */


	public String stringUntilEndOfStream() throws EOFException, IOException, InputStreamParserException
		{
		byte[] take = new byte[mBufferSize];
		int i = takeUntilEndOfStream(take);
		return new String(take, 0, i);
		}


	/**
	 * Takes bytes from a stream until the end of stream is reached.
	 * The bytes are passed into the array or stream.
	 *
	 * @param take A byte array or an OutputStream in which to take the bytes.
	 *
	 * @return the number of taken bytes.
	 *
	 * A call to getTakenLength() will return the number of characters taken.
	 *
	 * @exception IOException is passed through.
	 *
	 * @exception EOFException although this exception is indicated as being thrown. This call will not throw it.
	 *
	 * @exception InputStreamParserException although this exception is indicated as being thrown. This call will not
	 * throw it.
	 */


	public int takeUntilEndOfStream(byte[] take) throws EOFException, IOException, InputStreamParserException
		{
		int i;
		mLengthOfTake = 0;
		while (!compareNextEndOfStream())
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return mLengthOfTake;
		}


	/** See first method of this name for comments */
	public int takeUntilEndOfStream(OutputStream take) throws EOFException, IOException, InputStreamParserException
		{
		int i;
		mLengthOfTake = 0;
		while (!compareNextEndOfStream())
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return mLengthOfTake;
		}


	/**
	 * Ignores bytes from a stream until a certain byte sequence is found. Looks for a single byte sequence or
	 * one of a number of possible byte sequences as termination markers. Throws away the found termination marker.
	 * The ignored bytes are discarded.
	 *
	 * @param untilByteSequence
	 * <p>~ if untilByteSequence is an array of arrays then each sub-array inputs one of the
	 * possible terminating byte sequences.
	 * <p>~ if untilByteSequence is an array then it inputs the single terminating byte sequence.
	 * <p>~ if untilByteSequence is an array of strings then each string inputs one of the
	 * possible terminating byte sequences.
	 * <p>~ if untilByteSequence is a string then it inputs the single terminating byte sequence.
	 *
	 * @return the index in the array
	 * of the one that lead to the termination. This can be used to drive a switch statement. Indexes start at 0.
	 *
	 *
	 * Where a number of terminating sequences were passed in, a call to getWhichByteOrSequence() returns the index in the array
	 * of the one that lead to the termination. This can be used to drive a switch statement. Indexes start at 0.
	 *
	 *
	 * @exception IOException is passed through.
	 *
	 * @exception EOFException is thrown if an unexpected end of stream is reached. Use compareNextEndOfStream() to avoid
	 * this.
	 *
	 * @exception InputStreamParserException is thrown if a terminating byte sequence was longer than
	 * <listing>1<<powerOfTwoBufferSize-1 </listing> bytes where powerOfTwoBufferSize is a number given to the constructor.
	 *
	 */


	public int ignoreUntilByteSequence(String untilByteSequence) throws EOFException, IOException, InputStreamParserException
		{
		while (compareNextByteSequence(untilByteSequence, true) < 0)
			{
			readByte();
			}
		return mCase;
		}


	/** See first method of this name for comments */
	public int ignoreUntilByteSequence(String[] untilByteSequence) throws EOFException, IOException, InputStreamParserException
		{
		while (compareNextByteSequence(untilByteSequence, true) < 0)
			{
			readByte();
			}
		return mCase;
		}


	/** See first method of this name for comments */
	public int ignoreUntilByteSequence(byte[] untilByteSequence) throws EOFException, IOException, InputStreamParserException
		{
		while (compareNextByteSequence(untilByteSequence, true) < 0)
			{
			readByte();
			}
		return mCase;
		}


	/** See first method of this name for comments */
	public int ignoreUntilByteSequence(byte[][] untilByteSequence) throws EOFException, IOException, InputStreamParserException
		{
		while (compareNextByteSequence(untilByteSequence, true) < 0)
			{
			readByte();
			}
		return mCase;
		}


	/**
	 * Ignores bytes from a stream until a certain byte is found. Looks for a single byte or
	 * one of a number of possible bytes as termination markers. Throws away the found termination marker.
	 * The ignored bytes are discarded.
	 *
	 * @param untilByte if untilByte is an array of bytes then each byte is one of the
	 * possible terminating bytes.
	 * if untilByte is a byte then it inputs the single terminating byte.
	 * if untilByteSequence is a string then each character is one of the
	 * possible terminating bytes.
	 * if untilByteSequence is a character then it inputs the single terminating byte.
	 *
	 * @return the index in the array of the byte that lead to the termination. This can be used to drive a switch
	 * statement. Indexes start at 0. -1 is returned if no terminating byte was found.
	 *
	 * Where a number of terminating bytes were passed in, a call to getWhichByteOrSequence() returns the index in the array
	 * of the byte that lead to the termination. This can be used to drive a switch statement. Indexes start at 0.
	 * -1 is returned if no terminating byte was found.
	 *
	 * @exception IOException is passed through.
	 *
	 * @exception EOFException is thrown if an unexpected end of stream is reached. Use compareNextEndOfStream() to avoid
	 * this.
	 *
	 * @exception InputStreamParserException although this exception is indicated as being thrown. This call will not
	 * throw it.
	 */


	public int ignoreUntilByte(char untilByte) throws EOFException, IOException, InputStreamParserException
		{
		while (compareNextByte(untilByte, true) < 0)
			{
			readByte();
			}
		return mCase;
		}


	/** See first method of this name for comments */
	public int ignoreUntilByte(String untilByte) throws EOFException, IOException, InputStreamParserException
		{
		while (compareNextByte(untilByte, true) < 0)
			{
			readByte();
			}
		return mCase;
		}


	/** See first method of this name for comments */
	public int ignoreUntilByte(byte untilByte) throws EOFException, IOException, InputStreamParserException
		{
		while (compareNextByte(untilByte, true) < 0)
			{
			readByte();
			}
		return mCase;
		}


	/** See first method of this name for comments */
	public int ignoreUntilByte(byte[] untilByte) throws EOFException, IOException, InputStreamParserException
		{
		while (compareNextByte(untilByte, true) < 0)
			{
			readByte();
			}
		return mCase;
		}


	/**
	 * Takes bytes from a stream while its bytes are NOT one of a set of given bytes. Checks for a single byte or
	 * one of a number of possible bytes in the stream.
	 * The 'stringWhileNotByte' method family is identical to the 'takeWhileNotByte' family but returns a string as opposed
	 * to the number of characters read in.
	 *
	 * @param whileNotByte
	 * <p>~ if whileNotByte is an array of bytes then each byte is one of the
	 * disallowed bytes.
	 * <p>~ if whileNotByte is a byte then it inputs the single disallowed byte.
	 * <p>~ if whileNotByte is a string then each character is one of the
	 * disallowed bytes.
	 * <p>~ if whileNotByte is a character then it inputs the single disallowed byte.
	 *
	 * @return the string taken. (Note: Length limitation! See 'InputStreamParserException')
	 *
	 * Where a number of disallowed bytes were passed in, a call to getWhichByteOrSequence() returns the index in the array
	 * of the byte that lead to the termination. This can be used to drive a switch statement. Indexes start at 0.
	 * -1 is returned if no terminating byte was found.
	 *
	 * A call to getTakenLength() will return the number of characters taken.
	 *
	 * @exception IOException is passed through.
	 *
	 * @exception EOFException is thrown if an unexpected end of stream is reached. Use compareNextEndOfStream() to avoid
	 * this.
	 *
	 * @exception InputStreamParserException is thrown if a returned string was
	 * longer than <listing>1<<powerOfTwoBufferSize-1 </listing> bytes where powerOfTwoBufferSize is a number given to
	 * the constructor.
	 *
	 */


	public String stringWhileNotByte(char whileNotByte) throws EOFException, IOException, InputStreamParserException
		{
		byte[] take = new byte[mBufferSize];
		int i = takeWhileNotByte(take, whileNotByte);
		return new String(take, 0, i);
		}


	/** See first method of this name for comments */
	public String stringWhileNotByte(String whileNotByte) throws EOFException, IOException, InputStreamParserException
		{
		byte[] take = new byte[mBufferSize];
		int i = takeWhileNotByte(take, whileNotByte);
		return new String(take, 0, i);
		}


	/** See first method of this name for comments */
	public String stringWhileNotByte(byte whileNotByte) throws EOFException, IOException, InputStreamParserException
		{
		byte[] take = new byte[mBufferSize];
		int i = takeWhileNotByte(take, whileNotByte);
		return new String(take, 0, i);
		}


	/** See first method of this name for comments */
	public String stringWhileNotByte(byte[] whileNotByte) throws EOFException, IOException, InputStreamParserException
		{
		byte[] take = new byte[mBufferSize];
		int i = takeWhileNotByte(take, whileNotByte);
		return new String(take, 0, i);
		}


	/**
	 * Takes bytes from a stream while its bytes are NOT one of a set of given bytes. Checks for a single byte or
	 * one of a number of possible bytes in the stream.
	 * The bytes are passed into the array or stream.
	 *
	 * @param whileNotByte
	 * <p>~ if whileNotByte is an array of bytes then each byte is one of the
	 * disallowed bytes.
	 * <p>~ if whileNotByte is a byte then it inputs the single disallowed byte.
	 * <p>~ if whileNotByte is a string then each character is one of the
	 * disallowed bytes.
	 * <p>~ if whileNotByte is a character then it inputs the single disallowed byte.
	 *
	 * @return the number of taken bytes.
	 *
	 * Where a number of disallowed bytes were passed in, a call to getWhichByteOrSequence() returns the index in the array
	 * of the byte that lead to the termination. This can be used to drive a switch statement. Indexes start at 0.
	 * -1 is returned if no terminating byte was found.
	 *
	 * A call to getTakenLength() will return the number of characters taken.
	 *
	 * @exception IOException is passed through.
	 *
	 * @exception EOFException is thrown if an unexpected end of stream is reached. Use compareNextEndOfStream() to avoid
	 * this.
	 *
	 * @exception InputStreamParserException although this exception is indicated as being thrown. This call will not
	 * throw it.
	 *
	 */


	public int takeWhileNotByte(byte[] take, char whileNotByte) throws EOFException, IOException, InputStreamParserException
		{
		int i;
		mLengthOfTake = 0;
		while (compareNextByte(whileNotByte, false) < 0)
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return mLengthOfTake;
		}


	/** See first method of this name for comments */
	public int takeWhileNotByte(byte[] take, String whileNotByte) throws EOFException, IOException, InputStreamParserException
		{
		int i;
		mLengthOfTake = 0;
		while (compareNextByte(whileNotByte, false) < 0)
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return mLengthOfTake;
		}


	/** See first method of this name for comments */
	public int takeWhileNotByte(byte[] take, byte whileNotByte) throws EOFException, IOException, InputStreamParserException
		{
		int i;
		mLengthOfTake = 0;
		while (compareNextByte(whileNotByte, false) < 0)
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return mLengthOfTake;
		}


	/** See first method of this name for comments */
	public int takeWhileNotByte(byte[] take, byte[] whileNotByte) throws EOFException, IOException, InputStreamParserException
		{
		int i;
		mLengthOfTake = 0;
		while (compareNextByte(whileNotByte, false) < 0)
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return mLengthOfTake;
		}


	/** See first method of this name for comments */
	public int takeWhileNotByte(OutputStream take, char whileNotByte) throws EOFException, IOException, InputStreamParserException
		{
		int i;
		mLengthOfTake = 0;
		while (compareNextByte(whileNotByte, false) < 0)
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return mLengthOfTake;
		}


	/** See first method of this name for comments */
	public int takeWhileNotByte(OutputStream take, String whileNotByte) throws EOFException, IOException, InputStreamParserException
		{
		int i;
		mLengthOfTake = 0;
		while (compareNextByte(whileNotByte, false) < 0)
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return mLengthOfTake;
		}


	/** See first method of this name for comments */
	public int takeWhileNotByte(OutputStream take, byte whileNotByte) throws EOFException, IOException, InputStreamParserException
		{
		int i;
		mLengthOfTake = 0;
		while (compareNextByte(whileNotByte, false) < 0)
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return mLengthOfTake;
		}


	/** See first method of this name for comments */
	public int takeWhileNotByte(OutputStream take, byte[] whileNotByte) throws EOFException, IOException, InputStreamParserException
		{
		int i;
		mLengthOfTake = 0;
		while (compareNextByte(whileNotByte, false) < 0)
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return mLengthOfTake;
		}


	/**
	 * Takes bytes from a stream while its bytes are one of a set of given bytes. Checks for a single byte or
	 * one of a number of possible bytes in the stream.
	 * The 'stringWhileByte' method family is identical to the 'takeWhileByte' family but returns a string as opposed
	 * to the number of characters read in.
	 *
	 * @param whileByte
	 * <p>~ if whileByte is an array of bytes then each byte is one of the
	 * allowed bytes.
	 * <p>~ if whileByte is a byte then it inputs the single allowed byte.
	 * <p>~ if whileByte is a string then each character is one of the
	 * allowed bytes.
	 * <p>~ if whileByte is a character then it inputs the single disallowed byte.
	 *
	 * @return the string taken. (Note: Lenght limitation! See 'InputStreamParserException')
	 *
	 * A call to getTakenLength() will return the number of characters taken.
	 *
	 * @exception IOException is passed through.
	 *
	 * @exception EOFException is thrown if an unexpected end of stream is reached. Use compareNextEndOfStream() to avoid
	 * this.
	 *
	 * @exception InputStreamParserException is thrown if a returned string was
	 * longer than <listing>1<<powerOfTwoBufferSize-1 </listing> bytes where powerOfTwoBufferSize is a number given to
	 * the constructor.
	 *
	 */


	public String stringWhileByte(char whileByte) throws EOFException, IOException, InputStreamParserException
		{
		byte[] take = new byte[mBufferSize];
		int i = takeWhileNotByte(take, whileByte);
		return new String(take, 0, i);
		}


	/** See first method of this name for comments */
	public String stringWhileByte(String whileByte) throws EOFException, IOException, InputStreamParserException
		{
		byte[] take = new byte[mBufferSize];
		int i = takeWhileNotByte(take, whileByte);
		return new String(take, 0, i);
		}


	/** See first method of this name for comments */
	public String stringWhileByte(byte whileByte) throws EOFException, IOException, InputStreamParserException
		{
		byte[] take = new byte[mBufferSize];
		int i = takeWhileNotByte(take, whileByte);
		return new String(take, 0, i);
		}


	/** See first method of this name for comments */
	public String stringWhileByte(byte[] whileByte) throws EOFException, IOException, InputStreamParserException
		{
		byte[] take = new byte[mBufferSize];
		int i = takeWhileNotByte(take, whileByte);
		return new String(take, 0, i);
		}


	/**
	 * Takes bytes from a stream while its bytes are one of a set of given bytes. Checks for a single byte or
	 * one of a number of possible bytes in the stream.
	 * The bytes are passed into the array or stream.
	 *
	 * @param whileByte
	 * <p>~ if whileByte is an array of bytes then each byte is one of the
	 * allowed bytes.
	 * <p>~ if whileByte is a byte then it inputs the single allowed byte.
	 * <p>~ if whileByte is a string then each character is one of the
	 * allowed bytes.
	 * <p>~ if whileByte is a character then it inputs the single allowed byte.
	 *
	 * @return the number of taken bytes.
	 *
	 * A call to getTakenLength() will return the number of characters taken.
	 *
	 * @exception IOException is passed through.
	 *
	 * @exception EOFException is thrown if an unexpected end of stream is reached. Use compareNextEndOfStream() to avoid
	 * this.
	 *
	 * @exception InputStreamParserException although this exception is indicated as being thrown. This call will not
	 * throw it.
	 *
	 */


	public int takeWhileByte(byte[] take, char whileByte) throws EOFException, IOException, InputStreamParserException
		{
		int i;
		mLengthOfTake = 0;
		while (compareNextByte(whileByte, false) >= 0)
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return mLengthOfTake;
		}


	/** See first method of this name for comments */
	public int takeWhileByte(byte[] take, String whileByte) throws EOFException, IOException, InputStreamParserException
		{
		int i;
		mLengthOfTake = 0;
		while (compareNextByte(whileByte, false) >= 0)
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return mLengthOfTake;
		}


	/** See first method of this name for comments */
	public int takeWhileByte(byte[] take, byte whileByte) throws EOFException, IOException, InputStreamParserException
		{
		int i;
		mLengthOfTake = 0;
		while (compareNextByte(whileByte, false) >= 0)
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return mLengthOfTake;
		}


	/** See first method of this name for comments */
	public int takeWhileByte(byte[] take, byte[] whileByte) throws EOFException, IOException, InputStreamParserException
		{
		int i;
		mLengthOfTake = 0;
		while (compareNextByte(whileByte, false) >= 0)
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return mLengthOfTake;
		}


	/** See first method of this name for comments */
	public int takeWhileByte(OutputStream take, char whileByte) throws EOFException, IOException, InputStreamParserException
		{
		int i;
		mLengthOfTake = 0;
		while (compareNextByte(whileByte, false) >= 0)
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return mLengthOfTake;
		}


	/** See first method of this name for comments */
	public int takeWhileByte(OutputStream take, String whileByte) throws EOFException, IOException, InputStreamParserException
		{
		int i;
		mLengthOfTake = 0;
		while (compareNextByte(whileByte, false) >= 0)
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return mLengthOfTake;
		}


	/** See first method of this name for comments */
	public int takeWhileByte(OutputStream take, byte whileByte) throws EOFException, IOException, InputStreamParserException
		{
		int i;
		mLengthOfTake = 0;
		while (compareNextByte(whileByte, false) >= 0)
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return mLengthOfTake;
		}


	/** See first method of this name for comments */
	public int takeWhileByte(OutputStream take, byte[] whileByte) throws EOFException, IOException, InputStreamParserException
		{
		int i;
		mLengthOfTake = 0;
		while (compareNextByte(whileByte, false) >= 0)
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return mLengthOfTake;
		}


	/**
	 * Ignores bytes from a stream while its bytes are one of a set of given bytes. Checks for a single byte or
	 * one of a number of possible bytes in the stream.
	 * The ignored bytes are discarded.
	 *
	 * @param whileByte
	 * <p>~ if whileByte is an array of bytes then each byte is one of the
	 * allowed bytes.
	 * <p>~ if whileByte is a byte then it inputs the single allowed byte.
	 * <p>~ if whileByte is a string then each character is one of the
	 * allowed bytes.
	 * <p>~ if whileByte is a character then it inputs the single allowed byte.
	 *
	 * @exception IOException is passed through.
	 *
	 * @exception EOFException is thrown if an unexpected end of stream is reached. Use compareNextEndOfStream() to avoid
	 * this.
	 *
	 * @exception InputStreamParserException although this exception is indicated as being thrown. This call will not
	 * throw it.
	 *
	 */


	public void ignoreWhileByte(char whileByte) throws EOFException, IOException, InputStreamParserException
		{
		while (compareNextByte(whileByte, false) >= 0)
			{
			readByte();
			}
		return;
		}


	/** See first method of this name for comments */
	public void ignoreWhileByte(String whileByte) throws EOFException, IOException, InputStreamParserException
		{
		while (compareNextByte(whileByte, false) >= 0)
			{
			readByte();
			}
		return;
		}


	/** See first method of this name for comments */

	/** See first method of this name for comments */
	public void ignoreWhileByte(byte whileByte) throws EOFException, IOException, InputStreamParserException
		{
		while (compareNextByte(whileByte, false) >= 0)
			{
			readByte();
			}
		return;
		}


	/** See first method of this name for comments */
	public void ignoreWhileByte(byte[] whileByte) throws EOFException, IOException, InputStreamParserException
		{
		while (compareNextByte(whileByte, false) >= 0)
			{
			readByte();
			}
		return;
		}


	/**
	 * Ignores bytes from a stream while its bytes are NOT one of a set of given bytes. Checks for a single byte or
	 * one of a number of possible bytes in the stream.
	 * The ignored bytes are discarded.
	 *
	 * @param whileNotByte
	 * <p>~ if whileNotByte is an array of bytes then each byte is one of the
	 * disallowed bytes.
	 * <p>~ if whileNotByte is a byte then it inputs the single disallowed byte.
	 * <p>~ if whileNotByte is a string then each character is one of the
	 * disallowed bytes.
	 * <p>~ if whileNotByte is a character then it inputs the single disallowed byte.
	 *
	 * @return the index in the array
	 * of the byte that lead to the termination. This can be used to drive a switch statement. Indexes start at 0.
	 * -1 is returned if no terminating byte was found.
	 *
	 * Where a number of disallowed bytes were passed in, a call to getWhichByteOrSequence() returns the index in the array
	 * of the byte that lead to the termination. This can be used to drive a switch statement. Indexes start at 0.
	 * -1 is returned if no terminating byte was found.
	 *
	 * @exception IOException is passed through.
	 *
	 * @exception EOFException is thrown if an unexpected end of stream is reached. Use compareNextEndOfStream() to avoid
	 * this.
	 *
	 * @exception InputStreamParserException although this exception is indicated as being thrown. This call will not
	 * throw it.
	 *
	 */


	public int ignoreWhileNotByte(char whileNotByte) throws EOFException, IOException, InputStreamParserException
		{
		while (compareNextByte(whileNotByte, false) < 0)
			{
			readByte();
			}
		return mCase;
		}


	/** See first method of this name for comments */
	public int ignoreWhileNotByte(String whileNotByte) throws EOFException, IOException, InputStreamParserException
		{
		while (compareNextByte(whileNotByte, false) < 0)
			{
			readByte();
			}
		return mCase;
		}


	/** See first method of this name for comments */
	public int ignoreWhileNotByte(byte whileNotByte) throws EOFException, IOException, InputStreamParserException
		{
		while (compareNextByte(whileNotByte, false) < 0)
			{
			readByte();
			}
		return mCase;
		}


	/** See first method of this name for comments */
	public int ignoreWhileNotByte(byte[] whileNotByte) throws EOFException, IOException, InputStreamParserException
		{
		while (compareNextByte(whileNotByte, false) < 0)
			{
			readByte();
			}
		return mCase;
		}


	/**
	 * Takes the given number bytes from a stream.
	 * The bytes are passed into the array or stream.
	 * The 'stringLength' method is identical to 'takeLength' but returns a string as opposed
	 * to the number of characters read in.
	 *
	 * @param takeLength The number of bytes to take
	 *
	 * @return the string taken.
	 *
	 * @exception IOException is passed through.
	 *
	 * @exception EOFException is thrown if an unexpected end of stream is reached. Use compareNextEndOfStream() to avoid
	 * this.
	 *
	 * @exception InputStreamParserException is thrown if a returned string was
	 * longer than <listing>1<<powerOfTwoBufferSize-1 </listing> bytes where powerOfTwoBufferSize is a number given to
	 * the constructor.
	 *
	 */


	public String stringLength(int takeLength) throws EOFException, IOException, InputStreamParserException
		{
		byte[] take = new byte[mBufferSize];
		takeLength(take, takeLength);
		return new String(take, 0, takeLength);
		}


	/**
	 * Takes the given number bytes from a stream.
	 * The bytes are passed into the array or stream.
	 *
	 * @param takeLength The number of bytes to take
	 *
	 * @exception IOException is passed through.
	 *
	 * @exception EOFException is thrown if an unexpected end of stream is reached. Use compareNextEndOfStream() to avoid
	 * this.
	 *
	 * @exception InputStreamParserException although this exception is indicated as being thrown. This call will not
	 * throw it.
	 *
	 */


	public void takeLength(byte[] take, int takeLength) throws EOFException, IOException, InputStreamParserException
		{
		int i = 0;
		mLengthOfTake = 0;
		while (mLengthOfTake < takeLength)
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return;
		}


	/** See first method of this name for comments */
	public void takeLength(OutputStream take, int takeLength) throws EOFException, IOException, InputStreamParserException
		{
		int i = 0;
		mLengthOfTake = 0;
		while (mLengthOfTake < takeLength)
			{
			i = readByte();
			writeByte(take, (byte) i);
			}
		return;
		}


	/**
	 * Ignores the given number bytes from a stream.
	 *
	 * @exception IOException is passed through.
	 *
	 * @exception EOFException is thrown if an unexpected end of stream is reached. Use compareNextEndOfStream() to avoid
	 * this.
	 *
	 * @exception InputStreamParserException although this exception is indicated as being thrown. This call will not
	 * throw it.
	 *
	 */


	public void ignoreLength(int ignoreLength) throws EOFException, IOException, InputStreamParserException
		{
		int i = 0;
		while (i < ignoreLength)
			{
			readByte();
			i++;
			}
		return;
		}


	/**
	 * Matches a stream, at the point it is at, to one of a number of possible byte sequences or a single byte sequence.
	 * Throws away the matched byte sequence if found.
	 *
	 * @deprecated calls to this method should be replaced with calls to
	 * <listing>
	 * compareNextByteSequence( matchByteSequence, true );
	 * </listing>
	 *
	 * @param matchByteSequence
	 * <p>~ if matchByteSequence is an array of arrays then each sub-array inputs one of the possible
	 * matching byte sequences.
	 * <p>~ if matchByteSequence is an array then it inputs the single matching byte sequence.
	 * <p>~ if matchByteSequence is an array of strings then each string inputs one of the possible
	 * matching byte sequences.
	 * <p>~ if matchByteSequence is a string then it inputs the single matching byte sequence.
	 *
	 * @return the index in the array
	 * of the one that lead to the termination. This can be used to drive a switch statement. Indexes start at 0.
	 * -1 is returned if no terminating byte sequence was found.
	 *
	 * Where a number of terminating sequences were passed in, a call to getWhichByteOrSequence() returns the index in the array
	 * of the one that lead to the termination. This can be used to drive a switch statement. Indexes start at 0.
	 * -1 is returned if no terminating byte sequence was found.
	 *
	 * @exception IOException is passed through.
	 *
	 * @exception EOFException although this exception is indicated as being thrown. This call will not throw it.
	 *
	 * @exception InputStreamParserException is thrown if a terminating byte sequence was longer than
	 * <listing>1<<powerOfTwoBufferSize-1 </listing> bytes where powerOfTwoBufferSize is a number given to the constructor.
	 *
	 */


	public int matchByteSequence(String matchByteSequence) throws EOFException, IOException, InputStreamParserException
		{
		return compareNextByteSequence(matchByteSequence, true);
		}


	/** See first method of this name for comments
	 * @deprecated calls to this method should be replaced with calls to
	 * <listing>
	 * compareNextByteSequence( matchByteSequence, true );
	 * </listing>
	 *
	 */
	public int matchByteSequence(String[] matchByteSequence) throws EOFException, IOException, InputStreamParserException
		{
		return compareNextByteSequence(matchByteSequence, true);
		}


	/** See first method of this name for comments
	 * @deprecated calls to this method should be replaced with calls to
	 * <listing>
	 * compareNextByteSequence( matchByteSequence, true );
	 * </listing>
	 *
	 */
	public int matchByteSequence(byte[] matchByteSequence) throws EOFException, IOException, InputStreamParserException
		{
		return compareNextByteSequence(matchByteSequence, true);
		}


	/** See first method of this name for comments
	 * @deprecated calls to this method should be replaced with calls to
	 * <listing>
	 * compareNextByteSequence( matchByteSequence, true );
	 * </listing>
	 *
	 */
	public int matchByteSequence(byte[][] matchByteSequence) throws EOFException, IOException, InputStreamParserException
		{
		return compareNextByteSequence(matchByteSequence, true);
		}


	/**
	 * Matches a stream, at the point it is at, to one of a number of possible bytes or a single byte.
	 * Throws away the matched byte if found.
	 *
	 * @deprecated calls to this method should be replaced with calls to
	 * <listing>
	 * compareNextByte( matchByte, true );
	 * </listing>
	 *
	 * @param matchByte
	 * <p>~ if matchByte is an array of bytes then each byte is one of the possible
	 * match bytes.
	 * <p>~ if matchByte is a single byte then it is the single match byte.
	 * <p>~ if matchByte is a string then each character is one of the possible
	 * match bytes.
	 * <p>~ if matchByte is a single character then it is the single match byte.
	 *
	 * @return the index in the array
	 * of the one that lead to the termination. This can be used to drive a switch statement. Indexes start at 0.
	 * -1 is returned if no terminating byte sequence was found.
	 *
	 * Where a number of terminating sequences were passed in, a call to getWhichByteOrSequence() returns the index in the array
	 * of the one that lead to the termination. This can be used to drive a switch statement. Indexes start at 0.
	 * -1 is returned if no terminating byte sequence was found.
	 *
	 * @exception IOException is passed through.
	 *
	 * @exception EOFException although this exception is indicated as being thrown. This call will not throw it.
	 *
	 * @exception InputStreamParserException although this exception is indicated as being thrown. This call will not
	 * throw it.
	 *
	 */


	public int matchByte(char matchByte) throws EOFException, IOException, InputStreamParserException
		{
		return compareNextByte(matchByte, true);
		}


	/** See first method of this name for comments
	 * @deprecated calls to this method should be replaced with calls to
	 * <listing>
	 * compareNextByteSequence( matchByteSequence, true );
	 * </listing>
	 *
	 */
	public int matchByte(String matchByte) throws EOFException, IOException, InputStreamParserException
		{
		return compareNextByte(matchByte, true);
		}


	/** See first method of this name for comments
	 * @deprecated calls to this method should be replaced with calls to
	 * <listing>
	 * compareNextByteSequence( matchByteSequence, true );
	 * </listing>
	 *
	 */
	public int matchByte(byte matchByte) throws EOFException, IOException, InputStreamParserException
		{
		return compareNextByte(matchByte, true);
		}


	/**
	 * Matches a stream, at the point it is at, to one of a number of possible bytes.
	 * Throws away the matched byte if found.
	 *
	 * @deprecated calls to this method should be replaced with calls to
	 * <listing>
	 * compareNextByte( matchByte, true );
	 * </listing>
	 *
	 * @param matchByte each byte is one of the possible match bytes.
	 *
	 * @return the index in the array
	 * of the byte that lead to the termination. This can be used to drive a switch statement. Indexes start at 0.
	 * -1 is returned if no terminating byte sequence was found.
	 *
	 * A call to getWhichByteOrSequence() returns the index in the array
	 * of the one that lead to the termination. This can be used to drive a switch statement. Indexes start at 0.
	 * -1 is returned if no terminating byte was found.
	 *
	 * @exception IOException is passed through.
	 *
	 * @exception EOFException although this exception is indicated as being thrown. This call will not throw it.
	 *
	 * @exception InputStreamParserException although this exception is indicated as being thrown. This call will not
	 * throw it.
	 *
	 */


	public int matchByte(byte[] matchByte) throws EOFException, IOException, InputStreamParserException
		{
		return compareNextByte(matchByte, true);
		}


	/**
	 * Looks ahead into the stream to see if we are at the end of the stream.
	 * Unlike most EOS functions, it is not
	 * necessary to read off the end of stream before this method returns true. Reading off the end of stream will throw
	 * an exception.
	 *
	 * @return true if the next read would throw an EOSexception
	 *
	 * @exception IOException is passed through.
	 *
	 * @exception InputStreamParserException although this exception is indicated as being thrown. This call will not
	 * throw it.
	 *
	 */


	public boolean compareNextEndOfStream() throws IOException, InputStreamParserException
		{
		if (mIndexOutOfInputBuffer != mIndexInOfInputBuffer) return false;
		return !fetchByte();
		}


	/**
	 * Looks ahead into the stream to see if the first bytes in the stream will match one of the given byte sequences or
	 * a single given byte sequence. Removes the bytes if ClearMatch is true.
	 *
	 * @param compareNextByteSequence
	 * <p>~ if compareNextByteSequence is an array of arrays then each sub-array inputs one of the possible
	 * byte sequences to compare.
	 * <p>~ if compareNextByteSequence is an array then it inputs the single byte sequence to compare.
	 * <p>~ if compareNextByteSequence is an array of strings then each string inputs one of the possible
	 * byte sequences to compare.
	 * <p>~ if compareNextByteSequence is a string then it inputs the single byte sequence to compare.
	 *
	 * @param ClearMatch if true then any matched bytes will be removed from the stream. Otherwise they are preserved.
	 *
	 * @return the index of the byte sequence sub-array in matchByteSequence. if matchByteSequence is a single array
	 * then 0. If no match was found then -1 is returned.
	 *
	 */


	public int compareNextByteSequence(String compareNextByteSequence, boolean ClearMatch) throws EOFException, IOException, InputStreamParserException
		{
		return compareNextByteSequence(compareNextByteSequence.getBytes(), ClearMatch);
		}


	/** See first method of this name for comments */
	public int compareNextByteSequence(String[] compareNextByteSequence, boolean ClearMatch) throws EOFException, IOException, InputStreamParserException
		{
		byte[][] byteSequence = new byte[compareNextByteSequence.length][];
		for (int i = 0; i < compareNextByteSequence.length; i++)
			byteSequence[i] = compareNextByteSequence[i].getBytes();
		return compareNextByteSequence(byteSequence, ClearMatch);
		}


	/** See first method of this name for comments */
	public int compareNextByteSequence(byte[] compareNextByteSequence, boolean ClearMatch) throws EOFException, IOException, InputStreamParserException
		{
		byte[][] lcompareNextByteSequence = new byte[1][];
		lcompareNextByteSequence[0] = compareNextByteSequence;
		return compareNextByteSequence(lcompareNextByteSequence, ClearMatch);
		}


	public int compareNextByteSequence(byte[][] matchSequence, boolean ClearMatch) throws EOFException, IOException, InputStreamParserException
		{
		LOOP: for (int n = 0; n < matchSequence.length; n++)   //For each matchByteSequence sequence
			{
			//Load the Circular Buffer sufficiently to compare

			while (((mIndexInOfInputBuffer - mIndexOutOfInputBuffer) & mBufferMask) < matchSequence[n].length)
				if (!fetchByte()) continue LOOP; //This sequence would run off eof! Try next sequence.

			//Compare with loaded Circular Buffer
			for (int i = 0; i < matchSequence[n].length; i++)
				{
				if (!matchBytes(matchSequence[n][i], mInputBuffer[(mIndexOutOfInputBuffer + i) & mBufferMask])) 
					continue LOOP;
				}

			if (ClearMatch) mIndexOutOfInputBuffer = (mIndexOutOfInputBuffer + matchSequence[n].length) & mBufferMask;  //Clear the matched word from buffer
			mCase = n;                                     //Save the index of the sequence found
			return n;                                    //return the index of the sequence found
			}
		mCase = -1;                                     //Save -1 meaning no sequence found
		return -1;                                    //return -1 meaning no sequence found
		}


	/**
	 * Looks ahead into the stream to see if the first byte in the stream will match one of the given bytes or
	 * a single given byte. Removes the byte if ClearMatch is true.
	 *
	 * @param compareNextByte
	 * <p>~ if compareNextByte is an array then each sub-array inputs one of the possible
	 * bytes to compare.
	 * <p>~ if compareNextByte is a single byte then it inputs the single byte to compare.
	 * <p>~ if compareNextByteSequence is a string then each character inputs one of the possible
	 * bytes to compare.
	 * <p>~ if compareNextByte is a char then it inputs the single byte to compare.
	 *
	 * @param ClearMatch if true then any matched byte will be removed from the stream. Otherwise it is preserved.
	 *
	 * @return the index of the byte in the matchByteByte array. if matchByteByte is a single byte 0. If
	 * no match was found then -1 is returned.
	 *
	 */


	public int compareNextByte(char compareNextByte, boolean ClearMatch) throws EOFException, IOException, InputStreamParserException
		{
		return compareNextByte((byte) compareNextByte, ClearMatch);
		}

	/** See first method of this name for comments */
	public int compareNextByte(String compareNextByte, boolean ClearMatch) throws EOFException, IOException, InputStreamParserException
		{
		return compareNextByte(compareNextByte.getBytes(), ClearMatch);
		}

	/** See first method of this name for comments */
	public int compareNextByte(byte compareNextByte, boolean ClearMatch) throws EOFException, IOException, InputStreamParserException
		{
		//Load the Circular Buffer sufficiently to compare
		while (((mIndexInOfInputBuffer - mIndexOutOfInputBuffer) & mBufferMask) < 1)
			if (!fetchByte())
				{
				mCase = -1;
				return -1;
				}

		//Compare with loaded Circular Buffer
		if (!matchBytes(compareNextByte, mInputBuffer[mIndexOutOfInputBuffer]))
			{
			mCase = -1;
			return -1;
			}

		if (ClearMatch)
			mIndexOutOfInputBuffer = (mIndexOutOfInputBuffer + 1) & mBufferMask;  //Clear the matched byte from buffer

		//Save the index of the sequence found
		mCase = 0;

		//return the index of the sequence found
		return 0;
		}

	/** See first method of this name for comments */
	public int compareNextByte(byte[] matchByte, boolean ClearMatch) throws EOFException, IOException, InputStreamParserException
		{
		LOOP: for (int n = 0; n < matchByte.length; n++)   //For each matchByte
			{
			//Load the Circular Buffer sufficiently to compare
			while (((mIndexInOfInputBuffer - mIndexOutOfInputBuffer) & mBufferMask) < 1)
				if (!fetchByte()) continue LOOP; //This sequence would run off eof! Try next sequence.
			//Compare with loaded Circular Buffer
			if (!matchBytes(matchByte[n], mInputBuffer[mIndexOutOfInputBuffer])) continue LOOP;
			if (ClearMatch) mIndexOutOfInputBuffer = (mIndexOutOfInputBuffer + 1) & mBufferMask;  //Clear the matched byte from buffer
			mCase = n;                                     //Save the index of the sequence found
			return n;                                    //return the index of the sequence found
			}
		mCase = -1;                                     //Save -1 meaning no byte found

		// throw new InputStreamParserException
		//	 ("Expected to match "+getStringOfByteSequence(matchByteSequence)+" found '"+new String(buffer,0,indexToBuffer)+"'\n");

		return -1;                                    //return -1 meaning no byte found
		}


	/**
	 * Looks ahead into the stream to see if the first bytes in the stream can be identified as an abbreviation for
	 * or full match for one of the given byte sequences. Removes the bytes from the stream if ClearMatch is true.
	 *
	 * An abbreviated byte sequence must match up to the point of where an abbreviation byte is found.
	 * For example 'Inc.' in the stream, would be accepted as an abbreviation for 'Incorporated' if full stop
	 * was defined as an abbreviator in the array of abbreviators passed into the method.
	 * Space can also be defined as an abbreviator so that 'Inc ' would be accepted. Where space is one of the
	 * abbreviators then end of stream is also considered as an abbreviator. So if the last three characters in the
	 * stream were 'Inc' then it would be accepted.
	 *
	 * @param matchSequence
	 * <p>~ if matchSequence is an array of arrays then each sub-array inputs one of the possible
	 * byte sequences to identify.
	 * <p>~ if matchSequence is an array then it inputs the single byte sequence to identify.
	 * <p>~ if matchSequence is an array of strings then each string inputs one of the possible
	 * byte sequences to identify.
	 * <p>~ if matchSequence is a string then it inputs the single byte sequence to identify.
	 *
	 * @param abbreviators bytes that are considered to be valid abbreviaton characters in the stream.
	 *
	 * @param ClearMatch if true then any matched bytes will be removed from the stream. Otherwise they are preserved.
	 *
	 * @return the indexes of the byte sequence sub-arrays in matchSequence that are possable matches for the
	 * abbreviation in the stream. See below to look at what happens when a full match is found.
	 *
	 * A call to getWhichByteOrSequence() returns the index in the array of any full match if there is one.
	 * This can be used to drive a switch statement. Indexes start at 0.
	 * -1 is returned if no fully matching byte sequence was found.
	 *
	 * A call to getTakenLength() will return the number of characters taken.
	 *
	 */


	public int[] compareAbbreviatedNextByteSequence(String matchSequence, String abbreviators, boolean ClearMatch) throws EOFException, IOException, InputStreamParserException
		{
		return compareAbbreviatedNextByteSequence(matchSequence.getBytes(), abbreviators.getBytes(), ClearMatch);
		}


	/** See first method of this name for comments */
	public int[] compareAbbreviatedNextByteSequence(String[] matchSequence, String abbreviators, boolean ClearMatch) throws EOFException, IOException, InputStreamParserException
		{
		byte[][] byteSequence = new byte[matchSequence.length][];
		for (int i = 0; i < matchSequence.length; i++)
			byteSequence[i] = matchSequence[i].getBytes();
		return compareAbbreviatedNextByteSequence(byteSequence, abbreviators.getBytes(), ClearMatch);
		}


	/** See first method of this name for comments */
	public int[] compareAbbreviatedNextByteSequence(byte[] matchSequence, byte[] abbreviators, boolean ClearMatch) throws EOFException, IOException, InputStreamParserException
		{
		byte[][] lmatchSequence = new byte[1][];
		lmatchSequence[0] = matchSequence;
		return compareAbbreviatedNextByteSequence(lmatchSequence, abbreviators, ClearMatch);
		}


	public int[] compareAbbreviatedNextByteSequence(byte[][] matchSequence, byte[] abbreviators, boolean ClearMatch) throws EOFException, IOException, InputStreamParserException
		{
		int[] results = new int[matchSequence.length];
		int indexOfResults = 0;
		int toClear = 0;
		mCase = -1;


		MATCHES: for (int n = 0; n < matchSequence.length; n++)   //For each matchByteSequence sequence
			{
			boolean fullMatch = true;
			//Load the Circular Buffer sufficiently to compare
			while (((mIndexInOfInputBuffer - mIndexOutOfInputBuffer) & mBufferMask) < matchSequence[n].length)
				if (!fetchByte()) break; //This sequence would run off eof! Don't read any more!
			//Compare with loaded Circular Buffer
			int i;
			BYTES: for (i = 0; i < matchSequence[n].length/*or end of buffer*/ ; i++)
				{
				if (((mIndexOutOfInputBuffer + i) & mBufferMask) == mIndexInOfInputBuffer)
					{ //The eof has been reached and so special rules apply
					//Look through to see if space is an abbreviator and if so regard eof as an abbreviator
					for (int j = 0; j < abbreviators.length; j++)
						{
						if (abbreviators[j] == ' ')
							{
							fullMatch = false;
							break BYTES;
							} //matched to abbreviator OK.
						}
					continue MATCHES; //try next byte sequence
					}
				//eof has not been reached
				//Look through to see if this character is an abbreviator is preasent
				for (int j = 0; j < abbreviators.length; j++)
					{
					if (abbreviators[j] == mInputBuffer[(mIndexOutOfInputBuffer + i) & mBufferMask])
						{
						fullMatch = false;
						break BYTES;
						} //matched to abbreviator OK.
					}
				if (!matchBytes(matchSequence[n][i], mInputBuffer[(mIndexOutOfInputBuffer + i) & mBufferMask]))
					continue MATCHES; //contradiction try next byte sequence
				}
			//if it gets here it has matched either to a shortener, the eof or the whole byte sequence.
			if (i > toClear) toClear = i;
			if (fullMatch) mCase = n;
			results[indexOfResults++] = n;  //Save the index of the sequence found in our results array.
			}

		if (ClearMatch) mIndexOutOfInputBuffer = (mIndexOutOfInputBuffer + toClear) & mBufferMask;  //Clear the matched word from buffer
		int[] finalResults = new int[indexOfResults];
		for (int i = 0; i < indexOfResults; i++) finalResults[i] = results[i];
		return finalResults;                                             //return array of matches if any
		}


	/**
	 * Reads one byte.
	 *
	 * @return  The byte read.
	 *
	 * @exception IOException is passed through.
	 *
	 * @exception EOFException is thrown if an unexpected end of stream is reached. Use compareNextEndOfStream() to avoid
	 * this.
	 *
	 */


	public int readByte() throws EOFException, IOException
		{
		if (mIndexOutOfInputBuffer != mIndexInOfInputBuffer)
			{
			//Get byte in Circular Buffer
			int i = (int) mInputBuffer[mIndexOutOfInputBuffer];
			mIndexOutOfInputBuffer = (mIndexOutOfInputBuffer + 1) & mBufferMask;
			mLengthOfRead++;
			return i;
			}
		int i = mInputStream.read();
		if (-1 == i)
			{
			mCase = -1;
			throw new EOFException("Unexpected End Of Stream!\n");
			}      //end of stream reached
		mLengthOfRead++;
		return i;
		}


	/**
	 * Each time this method is called the current position is stored and data is buffered from that position
	 * onwards. The readPositionRestore() method allows you to go back to a previously stored position.
	 * The positions are stored on a stack and so calls to store and restore can be nested.
	 * The stack is limited to 256 entries and an exception will be thrown if this is exceeded.
	 *
	 * Each call to store returns an integer that must be used as the parameter to the corresponding restore method.
	 * This integer holds an index into the stack. This means that you can restor to a specific stored position.
	 * When you restore then all positions stored after the position you restore to, will be lost and there entries
	 * on the stack effectively cleared. Thus you must never attempt to restore forwards of the current position!
	 *
	 * When you call restore with 0 as a parameter the stack will be cleared and the buffering will cease but
	 * the position will stay where it is. Note that 0 is never returned from the store method.
	 *
	 * IMPORTANT: As soon as a position is stored then data from that point on is held in the InputStreamParser buffer
	 * which can overflow. So never use a call to store without a corresponding call to restore. e.g. if you have
	 * code which branches on error conditions etc you must restore appropriatly.
	 *
	 * @return  stackPointerReference as passed into from readPositionRestore( )
	 *
	 */


	public int readPositionStore() throws InputStreamParserException
		{
		mBufferIndexStack[mBufferIndexStackPointer++] = mIndexOutOfInputBuffer;
		if (256 == mBufferIndexStackPointer)
			throw new InputStreamParserException("readPositionStore() may not exceed 256 stored positions!" + mBufferSize + "\n");
		return mBufferIndexStackPointer;
		}


	/**
	 * This method goes with the readPositionStore() method and the comments for that method should explain
	 * this method.
	 *
	 * @param  stackPointerReference as returned from readPositionStore( )
	 *
	 */


	public void readPositionRestore(int stackPointerReference) throws InputStreamParserException
		{
		if (stackPointerReference == 0)
			{
			mBufferIndexStackPointer = 0;
			return;
			}
		if (stackPointerReference < 0)
			throw new InputStreamParserException("readPositionRestore() parameter wildly out of range!" + mBufferSize + "\n");
		if (stackPointerReference > mBufferIndexStackPointer)
			throw new InputStreamParserException("readPositionRestore() attempt to restore forward of current position!" + mBufferSize + "\n");
		mBufferIndexStackPointer = stackPointerReference;
		mIndexOutOfInputBuffer = mBufferIndexStack[--mBufferIndexStackPointer];
		return;
		}




	/*
	 * Writes one byte into an output stream or array.
	 * Note that mLengthOfTake is used as an intex into the array and so it should have been set to 0 at some point.
	 *
	 * @param b A byte array or string or byte or char to be injected into the take byte array.
	 *
	 * @exception IOException is passed through.
	 *
	 */


	private void writeByte(OutputStream take, byte b) throws IOException
		{
		take.write((int) b);
		mLengthOfTake++;
		return;
		}


	/* See first method of this name for comments */
	private void writeByte(byte[] take, byte b)
		{
		take[mLengthOfTake++] = b;
		return;
		}





	/*
	 * Fetches a byte from the input stream and puts in the Circular Buffer.
	 *
	 * @return true if sucessful false if EOF reached
	 *
	 */


	private boolean fetchByte() throws IOException, InputStreamParserException
		{
		int i = mInputStream.read();
		if (i == -1) return false; //End of stream
		mInputBuffer[mIndexInOfInputBuffer] = (byte) i;
		mIndexInOfInputBuffer = (mIndexInOfInputBuffer + 1) & mBufferMask;
		//check for buffer overflow eg write position overwrites read position
		if (mIndexOutOfInputBuffer == mIndexInOfInputBuffer)
			throw new InputStreamParserException("Buffer overflowed. Declare larger buffer in constructor! it was" + mBufferSize + "\n");
		//check for buffer overflow eg write position overwrites stored positions from readPositionStore() method
		if (mBufferIndexStackPointer > 0 && mBufferIndexStack[0] == mIndexInOfInputBuffer)
			throw new InputStreamParserException("Buffer overflowed. Declare larger buffer in constructor! it was" + mBufferSize + "\n");
		return true;
		}




	/*
	 * Compares two bytes considering compare flag rules.
	 *
	 * @param a A byte.
	 * @param b A byte.
	 *
	 *
	 */


	private boolean matchBytes(byte a, byte b)
		{
		if ((mCompareFlags & 0x01) > 0)
			{
			if (a > 96 && a < 123) a -= 32;
			if (b > 96 && b < 123) b -= 32;
			}
		return (a == b);
		}





	/*
	*
	* Private properties
	*
	*/

	private final InputStream mInputStream;
	private int mLengthOfTake;
	private int mLengthOfRead;
	private int mCase;
	private int mBufferSize;
	private int mBufferMask;
	private byte[] mInputBuffer;                //Circular Buffer used during a possible matching sequence
	private int mIndexInOfInputBuffer = 0;                         //Index for above buffer
	private int mIndexOutOfInputBuffer = 0;                        //Index for above buffer
	private int mBufferIndexStackPointer;                   //Used by the BufferIndexStack
	private int[] mBufferIndexStack;                        //Used by the readPosition*() methods
	private int mCompareFlags;

	}
