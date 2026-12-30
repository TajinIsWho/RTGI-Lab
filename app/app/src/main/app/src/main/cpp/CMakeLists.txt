cmake_minimum_required(VERSION 3.22.1)
project(rtgilab)

add_library(rtgilab SHARED native-lib.cpp)

find_library(log-lib log)

target_link_libraries(
    rtgilab
    ${log-lib}
    vulkan
)
