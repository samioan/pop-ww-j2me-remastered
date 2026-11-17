// Small platform-independent helpers shared by the game host and the launcher: SHA-256, the JAR's
// central directory, and the identity of the supported JAR. Nothing here depends on the engine.
#pragma once
#include <cstddef>
#include <cstdint>
#include <string>
#include <vector>

namespace pophost {

std::string sha256Hex(const std::vector<std::uint8_t>& data);

struct ZipEntry {
    std::string name;
    std::vector<std::uint8_t> data;
};

// One file in a ZIP/JAR's central directory, with where its (possibly compressed) bytes start.
struct ZipDirEntry {
    std::string name;
    unsigned method = 0;            // 0 stored, 8 deflated
    std::size_t compressed = 0, uncompressed = 0, dataStart = 0;
};

// Lists the file entries (not directories) of a ZIP/JAR image, checking every offset against its size.
bool readZipDirectory(const std::vector<std::uint8_t>& archive, std::vector<ZipDirEntry>& out, std::string& error);

// Reads every stored/deflated file entry from a ZIP/JAR image (host_zip.cpp, with inflate.cpp
// inflater). Returns false on a malformed archive.
bool readZip(const std::vector<std::uint8_t>& archive, std::vector<ZipEntry>& out, std::string& error);

// Identity of the JAR this executable was built for: Gameloft's Prince of Persia: Warrior Within for the Nokia N90 (352x416), MIDlet 1.0.5.
constexpr const char* kExpectedJarSha256 = "519999af2e67ee316992345b7360907585edae703ba51a1798a2498590bae413";
constexpr const char* kExpectedJarName = "Prince of Persia: Warrior Within 1.0.5 for the Nokia N90, 352x416 (POPWW_NOKIA_N90_EN_105.jar)";
constexpr const wchar_t* kUserFolder = L"PrinceOfPersiaWW";
// What the MIDlet and the handset report (manifest values; the platform the game expects).
constexpr const char* kMidletVersion = "1.0.5";
constexpr const char* kMidletName = "Prince Of Persia - Warrior Within";
constexpr const char* kPlatform = "NokiaN90";

// Files the engine opens (level, sprite and sound banks, images). Used to validate a data directory.
const std::vector<std::string>& requiredDataFiles();

} // namespace pophost
