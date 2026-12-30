#include <jni.h>
#include <string>
#include <vector>
#include <vulkan/vulkan.h>

extern "C" JNIEXPORT jstring JNICALL
Java_dev_openai_rtgilab_MainActivity_vulkanStatus(
    JNIEnv* env, jobject
) {
    uint32_t version = VK_API_VERSION_1_0;

    auto enumerateVersion =
        reinterpret_cast<PFN_vkEnumerateInstanceVersion>(
            vkGetInstanceProcAddr(
                VK_NULL_HANDLE,
                "vkEnumerateInstanceVersion"
            )
        );

    if (enumerateVersion) {
        enumerateVersion(&version);
    }

    std::string result = "Vulkan loader: " +
        std::to_string(VK_VERSION_MAJOR(version)) + "." +
        std::to_string(VK_VERSION_MINOR(version)) + "." +
        std::to_string(VK_VERSION_PATCH(version));

    VkApplicationInfo app{VK_STRUCTURE_TYPE_APPLICATION_INFO};
    app.pApplicationName = "RTGI Lab";
    app.apiVersion = VK_API_VERSION_1_3;

    VkInstanceCreateInfo ci{
        VK_STRUCTURE_TYPE_INSTANCE_CREATE_INFO
    };
    ci.pApplicationInfo = &app;

    VkInstance instance = VK_NULL_HANDLE;

    VkResult r = vkCreateInstance(&ci, nullptr, &instance);

    if (r != VK_SUCCESS) {
        result += "\nVulkan 1.3 unavailable. Error: " +
            std::to_string(r);
        return env->NewStringUTF(result.c_str());
    }

    uint32_t count = 0;
    vkEnumeratePhysicalDevices(instance, &count, nullptr);

    std::vector<VkPhysicalDevice> devices(count);

    if (count) {
        vkEnumeratePhysicalDevices(
            instance, &count, devices.data()
        );

        VkPhysicalDeviceProperties props{};
        vkGetPhysicalDeviceProperties(devices[0], &props);

        result += "\nGPU: ";
        result += props.deviceName;
    }

    result += "\nVulkan 1.3 instance created.";

    vkDestroyInstance(instance, nullptr);

    return env->NewStringUTF(result.c_str());
}
