# JavaStreamParser
This class is ideal for extracting data from an input stream. The extracted data can be provided in byte arrays or or fed to any output stream or provided as strings. It can be used simply to extract bytes between two given delemiters, read simple record formats or it can serve to interpret far more complex syntaxes.





public class InputStreamParser
extends java.lang.Object

For parsing input streams and feeding the results into output streams, arrays or strings. Author: Tom de Havas
Approval: Chris Best or Ryan Baldwin
Circulation: NAL Only

<h2>General Information</h2>
#Recent Changes
The addition of readPositionStore() and readPositionRestore() methods allow for re-parsing a stream.
The addition of the 'compareAbbreveatedNextByteSequence' provides significant support for situations where byte sequences in an incoming stream can be abbreviated such as an enquiry from and SMS phone. E.g. Roch instead of rochester.

Case insensitivity has now been added. This is off by default but can be switched on and off via two methods. It effects all methods that compare bytes.

getLengthOfRead provides an indication of the number of bytes read so far.

The "match" methods have been depreciated to be replaced by the "compareNext" methods which do the same job but are a little more flexable. They return -1 when no match is found. The "match" methods used to throw an InputStreamParserException. This is now reserved for buffer overflows only.

You can now determine the buffer size in the constructor. It used to be 1024 by default. Pass in 10 to get a buffer of 1024.

There were a couple of methods that broke the naming conventions, these have been renamed.

There are methods to detect an end of stream before it happens, these should now be used rather than allowing an EOFException to be thrown. When match methods

Description
If you have an input stream and need to process the bytes coming in then this class provides the support you need. This class is ideal for extracting data from an input stream. The extracted data can be provided in byte arrays or or fed to any output stream or provided as strings. It can be used simply to extract bytes between two given delemiters, read simple record formats or it can serve to interpret far more complex syntaxes. Often you will be looking for a certain byte sequence or byte or reading to some other byte sequence or byte. Perhaps looking for one of a number of possible byte sequences. Bytes or byte sequences can be passed in as chars or strings making it very simple. This class provides you with an easy to use and very comprehensive set of methods that allow you to intelligently handle an incoming stream. You can use this class to extract data from almost any format you care to mention.

Look at InputStreamParserTests.java to see examples of the use of this class.

No provision is made in this class for going backwards on a stream, there is no 'seek' or push back operation as yet but it is intended to add such facilities at a later date.

Features
Highly orthogonal method set.
Methods optimised for both complex and simple cases.

Typical Applications
Extracting data from a communication stream or redirecting it
Extracting string between given delemiters e.g. [connect 2400]
Extracting a value for a given field e.g. [User]="Jimbo Bimbo"
Recieving data from radio transmissions where a stream of data might be interupted
Redirecting streams to appropriate handlers based on content
Simple extraction of data send between given bytes or byte sequences
Directing action to be taken based on recieved byte sequences
Simple reading of comma seperated variable files
Reading most formats of file or data stream

Functionality
 parse.ignoreUntilByte()
 parse.ignoreUntilByteSequence()
 parse.ignoreWhileByte()
 parse.ignoreWhileNotByte()
 parse.compareNextByte()
 parse.compareNextByteSequence()
 parse.compareAbbreviatedNextByteSequence()
 parse.takeUntilByte()
 parse.takeUntilByteSequence()
 parse.takeUntilEndOfStream()
 parse.takeWhileByte()
 parse.takeWhileNotByte()
 parse.takeLength()
 parse.ignoreLength()
 parse.stringUntilByte()
 parse.stringUntilByteSequence()
 parse.stringWhileByte()
 parse.stringWhileNotByte()
 parse.stringLength()
 parse.readByte()
 

Primary methods can be divided into 'Take', 'Ignore' and 'Compare' methods. All the 'take' methods are mirrored by 'string' methods that do the same thing but rather then putting the results into an array or a stream. The results are returned as a string.

'Take' methods, take bytes while or until a contition is met, putting them into the given array or stream.
'String' methods, take bytes while or until a contition is met, returning them as a string.
'Ignore' methods, ignore/skip bytes while or until a condition is met.
'Compare' methods, skip bytes provided they match one of a number of given byte sequences or byte sets.

The conditions to be met are typically those below but readers should look at the comments for each method to fully appreciate what that method can do.

Byte sequences or single bytes can be passed in as strings and chars if prefered, in all the conditions below. It is often more useful that way.

'UntilByteSequence' will read or ignore bytes until (up to) one of a number of given byte sequences. The recognised byte sequence is discarded.
'UntilByte' will read or ignore bytes until (up to) one of a number of given byte values.
'UntilEndOfStream' will read bytes until end of file. There is no ignoreUntilEndOfStream
'WhileByte' will read or ignore bytes while they are one of a number of given byte values.
'WhileNotByte' will read or ignore bytes while they are NOT one of a number of given byte values.
'Length' will read or ignore some length of bytes

NOTE: Where a number of possible bytes or byte sequences are passed into a method in an array for matching or as part of the 'Until' condition then the index of the one used is returned. The index returned can be used in the original array to find the byte or byte sequence or can be used in a switch statement. -1 is returned if no match was found.

NOTE: All 'Until' methods dispose of the byte or sequence when they find it e.g. takeUntilByte will return having thrown away the byte it was able to match.
Protocol
Once the constructor has been called and a input stream reference passed in then any other method may be called at any point. The constructor also takes a parameter powerOfTwoBufferSize this will allow the parser to have a buffer of size 2 to the power of the number passed in. Thus if you pass in 8 you will get a buffer of 256. You should not do anything that would return a string larger then 255 characters on any string method. Also you must not look for any byte sequence longer than 255 characters or the buffer will overflow. If you need a bigger buffer, pass in a bigger number! Three exceptions can be thrown. InputStreamParserException - This is thrown when there is an irrecoverable error in the operation of the Input Stream Parser. Usually a buffer overflow. EOFException - This is thrown by this class when an end of stream is reached unexpectedly normally the compareNextEndOfStream methode can be used to avoid this. IOException - is passed straight through. There is currently no provision for any kind of time out. The user must therfore time out on their own thread if they are concerned about this.


Reliability

Testing
See the test class.
Internal Failure Effects
There are no known internal falures.
External Failure Immunity
Supplying incorrect parameter values will usually lead to an exception sooner or later. Direct accessing the stream passed into InputStreamParser WILL cause problems. InputStreamParser has its own internal buffer so you will lose characters by bypassing it. Also EndOfStream on the stream is not necessarily the same as EndOfStream on the InputStreamParser. This is of corse to the buffering of characters.

where an array is passed in, in a take method, if it does not contain sufficient space an exception will be thrown.
where an sequence was not found or matched an exception will be thrown.


Application

Warnings
If you mess with the input stream outside of this object it may cause problems, as the object may buffer bytes read from the stream, from time to time. These bytes will be read in when the next method is called and will disrupt the stream.

If you are expecting one of say 6000 possible byte sequences held in a database, it would not be a good idea to create an array of these and pass them into one of this classes methods. Although it could be done, ask yourself whether you could not, with the addition of a delemiter, read the sequence until the delemiter and then allow the database to do the comparison work.

Be aware that the 'UntilByteSequence' and 'UntilByte' will throw away the terminating sequence or terminating byte when they find it. If you want to do 'UntilByte' but preserve the terminating byte in the stream then use a 'WhileNot' method instead. When a 'WhileNot' method finds a terminating byte it leaves it in the stream.

When using this on top of an InputStream you may need to provide some sort of timeout or it can wait forever.

If you have a couple of sequences you are looking for then the methods will always look through trying to match the sequences provided in the order they were provided. e.g. 'CATERPILLAR' 'CAT' will return which ever is first in the UntilByteSequence array when the word 'CATERPILLER' is in the stream.


Efficiency
Currently this class has not been optimised for efficiency. Where you pass in a single terminating sequence it simply puts it into the first eliment of an array of terminating sequences and calls the method that handles multiple terminating sequences. This is not a huge overhead and will be improved in the future.
Application Examples

Reading CSV, HTTP and XML files
An example of XML, HTTP and CSV parsing is given in 'InputStreamParserTests.java' There is also a file of test data for it to read. 
